pipeline {
    agent any
    stages {

        stage('Deploy - Develop') {
            steps {
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name develop-web --version-label web-develop-${BUILD_TAG}'
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name develop-worker --version-label worker-develop-${BUILD_TAG}'
                sh './run-build-acceptance-tests'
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
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name qa-web --version-label web-develop-${BUILD_TAG}'
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name qa-worker --version-label worker-develop-${BUILD_TAG}'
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
                sh './merge-develop-to-master'
                sh './deploy master-to-production'
                sh './run-build-acceptance-tests'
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