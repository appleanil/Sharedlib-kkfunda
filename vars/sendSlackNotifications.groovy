
// Define a reusable function that accepts the build status as an argument
// Default status will be STARTED if no argument is passed
def call(String buildStatus = 'STARTED') {

    // Check whether buildStatus is null or empty
    // If it is null or empty, assign SUCCESS as the default status
    buildStatus = buildStatus ?: 'SUCCESS'

    // Declare a variable to store the Slack notification color
    // Default color is RED
    def colorCode = '#FF0000'

    // Get the Jenkins job name and current build number
    // Example: SUCCESS: Job 'MyJob [5]'
    def subject = "${buildStatus}: Job '${env.JOB_NAME} [${env.BUILD_NUMBER}]'"

    // Create the complete Slack notification message
    // Include the Jenkins build URL so users can open the build
    def summary = "${subject} (${env.BUILD_URL})"

    // Check whether the current build status is STARTED
    if (buildStatus == 'STARTED') {

        // Set Slack notification color to YELLOW
        colorCode = '#FFFF00'

    // Check whether the current build status is SUCCESS
    } else if (buildStatus == 'SUCCESS') {

        // Set Slack notification color to GREEN
        colorCode = '#00FF00'

    // Check whether the current build status is ENDED
    } else if (buildStatus == 'ENDED') {

        // Set Slack notification color to GREY
        colorCode = '#808080'

    // If none of the above conditions match, treat it as FAILURE
    } else {

        // Set Slack notification color to RED
        colorCode = '#FF0000'
    }

    // Send the notification to the configured Slack channel
    slackSend(

        // Specify the Slack channel where the message should appear
        channel: '#dev-Jenkins',

        // Pass the notification color based on the build status
        color: colorCode,

        // Pass the complete notification message
        message: summary
    )
}
