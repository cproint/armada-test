pipeline {
    agent any
    stages {

        stage('Deploy - Develop') {
            steps {
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name develop-web --version-label web-xxxdevelop-2642-de3e6efcxxx'
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name develop-worker --version-label worker-xxxdevelop-2642-de3e6efcxxx'
                sh './run-smoke-tests'
            }
            post {
    				success {
        				slackSend channel: '#builds',
                  	color: 'good',
                  	message: "The pipeline ${currentBuild.fullDisplayName} completed successfully."
    				}
			}
        }

        stage('Deploy - QA') {
            steps {
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name qa-web --version-label web-develop-2642-de3e6efc'
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name qa-worker --version-label worker-develop-2642-de3e6efc'
                sh './run-regression-tests'
            }
            post {
    				success {
        				slackSend channel: '#builds',
                  	color: 'good',
                  	message: "The pipeline ${currentBuild.fullDisplayName} completed successfully."
    				}
			}            
        }

        stage('Sanity check') {
            steps {
                input "Does the qa environment look ok and all tests ran successfully?"
            }
        }

        stage('Deploy - Production') {
            steps {
                sh './deploy production'
                sh './run-smoke-tests'
            }
            post {
    				success {
        				slackSend channel: '#builds',
                  	color: 'good',
                  	message: "The pipeline ${currentBuild.fullDisplayName} completed successfully."
    				}
			}            
        }
    }
}