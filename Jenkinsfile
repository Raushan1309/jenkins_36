@Library('ansible-shared-library') _

node {

    stage('Load Configuration') {

        def config = readProperties file: 'resources/config.properties'

        echo "Environment: ${config.ENVIRONMENT}"
        echo "Code Base Path: ${config.CODE_BASE_PATH}"
        echo "Slack Channel: ${config.SLACK_CHANNEL_NAME}"

        ansiblePipeline(config)
    }
}
