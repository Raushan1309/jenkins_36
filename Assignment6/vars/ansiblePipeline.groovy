def call(Map config = [:]) {

    stage('Clone') {
        echo "Cloning code for environment: ${config.ENVIRONMENT}"

        checkout scm
    }

    stage('User Approval') {
        if (config.KEEP_APPROVAL_STAGE == 'true') {
            input message: "Do you want to continue deployment to ${config.ENVIRONMENT}?",
                  ok: 'Proceed'
        } else {
            echo "Approval stage skipped"
        }
    }

    stage('Playbook Execution') {
        echo "Executing Ansible playbook"
        echo "Code Base Path: ${config.CODE_BASE_PATH}"

        sh """
            ansible-playbook ${config.CODE_BASE_PATH}/playbook.yml
        """
    }

    stage('Notification') {
        echo "Slack Channel: ${config.SLACK_CHANNEL_NAME}"
        echo "Message: ${config.ACTION_MESSAGE}"
    }
}
