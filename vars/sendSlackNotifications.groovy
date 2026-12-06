
def call(String buildStatus = 'STARTED') {

    // Default build status
    buildStatus = buildStatus ?: 'SUCCESS'

    // Default values
    def colorCode = '#FF0000'

    def subject = "${buildStatus}: Job '${env.JOB_NAME} [${env.BUILD_NUMBER}]'"

    def summary = "${subject} (${env.BUILD_URL})"

    // Set notification color
    if (buildStatus == 'STARTED') {

        colorCode = '#FFFF00'

    } else if (buildStatus == 'SUCCESS') {

        colorCode = '#00FF00'

    } else if (buildStatus == 'ENDED') {

        colorCode = '#808080'

    } else {

        colorCode = '#FF0000'
    }

    // Send Slack notification
    slackSend(
        channel: '#dev-Jenkins',
        color: colorCode,
        message: summary
    )
}
