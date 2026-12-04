pipeline {
    agent any

    parameters {
        string(
            name: 'SELENIUM_BASE_URL',
            defaultValue: 'https://example.com',
            description: 'Web application base URL'
        )
    }

    environment {
        SELENIUM_BASE_URL = "${params.SELENIUM_BASE_URL}"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Verify Java and Maven') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'java -version && mvn -version'
                    } else {
                        bat 'java -version && mvn -version'
                    }
                }
            }
        }

        stage('Run Selenium Suite') {
            steps {
                dir('selenium-tests') {
                    script {
                        if (isUnix()) {
                            sh 'mvn clean test'
                        } else {
                            bat 'mvn clean test'
                        }
                    }
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'selenium-tests/target/surefire-reports/*.xml'
            archiveArtifacts allowEmptyArchive: true,
                             artifacts: 'selenium-tests/target/surefire-reports/**'
        }
    }
}
