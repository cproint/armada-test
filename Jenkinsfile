pipeline {
    agent any
    stages {
        /* "Build" and "Test" stages omitted */

        stage('Deploy - Develop') {
            steps {
                sh './deploy develop'
                sh './run-smoke-tests'
            }
        }

        stage('Deploy - QA') {
            steps {
                sh './deploy qa'
                sh './run-regression-tests'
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
        }
    }
}