pipeline {
    agent any
    triggers {
        githubPush()
    }
    stages {
        stage('Build') {
            steps {
                echo 'Building..'
                // Checkout the code from the repository that triggered the build
                checkout scm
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
