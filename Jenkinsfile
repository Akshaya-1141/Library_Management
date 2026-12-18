pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.10'
    }

    environment {
        IMAGE_NAME = 'library-management'
        CONTAINER_NAME = 'library-webapp'
    }

    stages {
        stage('SCM Synchronization') {
            steps {
                echo 'Fetching source code from GitHub...'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Validating Maven project...'
                bat 'mvn validate'
            }
        }

        stage('Build, Test & Coverage') {
            steps {
                echo 'Compiling, running JUnit tests, and generating JaCoCo coverage...'
                bat 'mvn clean package'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Running SonarQube static analysis...'
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar'
                }
            }
        }

        stage('Docker Build & Deploy') {
            when {
                expression { env.CHANGE_ID == null }
            }
            steps {
                echo 'Building and deploying Docker container on port 8081...'
                bat "docker build -t ${IMAGE_NAME}:latest ."
                bat "docker rm -f ${CONTAINER_NAME} 2>nul || exit /b 0"
                bat "docker run -d -p 8081:8080 --name ${CONTAINER_NAME} ${IMAGE_NAME}:latest"
            }
        }
    }

    post {
        success {
            echo 'Pipeline succeeded! Web App is live at http://localhost:8081'
        }
        failure {
            echo 'Pipeline failed. Check Console Output.'
        }
    }
}
