pipeline {
    agent any

    stages {
        stage('Build and Test') {
            steps {
                sh 'mvn -B clean package'
            }
        }
        stage('Docker Image') {
            steps {
                sh 'docker build -t webapp:${BUILD_NUMBER} -t webapp:latest .'
            }
        }
        stage('Deploy') {
            steps {
                sh 'docker rm -f webapp || true'
                sh 'docker run -d --name webapp --restart unless-stopped -p 80:8080 webapp:latest'
            }
        }
        stage('Health Check') {
            steps {
                sh 'curl -f --retry 10 --retry-delay 2 --retry-all-errors http://localhost'
            }
        }
    }
}
