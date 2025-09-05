pipeline {
    agent any
    tools { maven 'M3' }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build & Test') {
            steps {
                sh 'mvn clean test'
            }
        }
        stage('Archive Report') {
            steps {
                archiveArtifacts artifacts: 'target/TestReport.html', fingerprint: true
            }
        }
    }
}
