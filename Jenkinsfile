// Note: This Goovy script requires to read BUILD_TAG from 
// armada/develop branch. After that it would deploy on dev and qa
// Also, make sure sanity tests and regression tests located
// in armada-test repo runs using maven command
// Note: armada-test uses chrome as headless browser for running browser tests
//
//		Pseudocode Steps
//
//    1. Upon successful run of armada/develop jenkins job, run CICD pipeline job
//    2. Get the BUILD_TAG from armada/develop and deploy the build on Develop environment (Web and Worker tier)
//    3. Upon successful deployment of Develop Env, publish the message in Slack build channel
//    4. Run build acceptance tests on Develop environment.
//    5. If the TestResults are successful on develop environment (Step4) then deploy the above build on to QA Environment
//    6. Upon successful deployment of QA Env, publish the message in Slack build channel
//    7. Run automated regression tests on QA environment.
//    8. If the TestResults are successful on QA environment (Step7) then deploy the same develop build onto Staging Environment
//    9. Run automated regression tests on Staging environment.
//    10. If the TestResults are successful on Staging environment then there should be a manual confirmation whether to merge the build onto master and deploy the master build to Staging
//    11. Flip the Switch from Staging to Production


pipeline {
    agent any
    stages {

        stage('Deploy - Develop') {
            steps {
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name develop-web --version-label web-develop-${BUILD_TAG}'
                sh 'aws elasticbeanstalk update-environment --application-name armada --environment-name develop-worker --version-label worker-develop-${BUILD_TAG}'
                sh 'mvn pom.xml'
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