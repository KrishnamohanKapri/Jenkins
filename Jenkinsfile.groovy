pipeline {
    agent any
    triggers {
        githubPush()
    }
    stages {
        stage('Checkout') {
            steps {
                // Checkout the code from the repository that triggered the build
                checkout scm
            }
        }
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'Running verification script...'
                // Make the script executable
                sh 'chmod +x verify.sh'
                // Execute the script and check its output in the console
                sh './verify.sh'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying....'
            }
        }
    }
}
