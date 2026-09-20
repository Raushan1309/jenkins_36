@Library('ansible-shared-library') _

node {

    stage('Load Configuration') {

        checkout scm

        def config = readProperties file: 'Assignment_6/resources/config.properties'

        echo "Environment: ${config.ENVIRONMENT}"
        echo "Code Base Path: ${config.CODE_BASE_PATH}"
        echo "Slack Channel: ${config.SLACK_CHANNEL_NAME}"

        ansiblePipeline(config)
    }
}
