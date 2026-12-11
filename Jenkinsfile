pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {
        stage('Git Checkout') {
            steps {
                echo 'Git checkout successful'
            }
        }

        stage('Build Auth Service') {
            steps {
                dir('Auth-service') {
                    bat 'mvn clean package -DskipTests'
                }
            }
        }

        stage('Build Product Service') {
            steps {
                dir('Product-Service') {
                    bat 'mvn clean package -DskipTests'
                }
            }
        }
    }

    post {
        success {
            echo 'E-Commerce build successful'
        }
        failure {
            echo 'E-Commerce build failed'
        }
    }
}
