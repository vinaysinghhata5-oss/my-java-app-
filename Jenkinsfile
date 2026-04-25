@Library('my-shared-library') _

pipeline {
    agent any

    environment {
        APP_NAME   = 'my-java-app'
        IMAGE_NAME = 'vinay/my-java-app'
        IMAGE_TAG  = "v${BUILD_NUMBER}"
        CONTAINER  = 'java-app-container'
        PORT       = '9090'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Cloning repository...'
                checkout scm
            }
        }
        stage('Build') {
            steps {
                buildJava("${APP_NAME}")
            }
        }
        stage('Test') {
            steps {
                testJava("${APP_NAME}")
            }
        }
        stage('Docker Build') {
            steps {
                dockerBuild("${IMAGE_NAME}", "${IMAGE_TAG}")
            }
        }
        stage('Docker Deploy') {
            steps {
                dockerDeploy("${IMAGE_NAME}", "${IMAGE_TAG}", "${CONTAINER}", "${PORT}")
            }
        }
    }

    post {
        success { echo "✅ SUCCESS! Running at http://localhost:${env.PORT}" }
        failure { echo "❌ FAILED! Check logs above." }
        always  { echo "Build #${env.BUILD_NUMBER} finished." }
    }
}
