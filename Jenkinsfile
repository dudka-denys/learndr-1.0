pipeline {
    agent any

    stages {
        stage('Build and test') {
            steps {
                sh './mvnw -B clean verify'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'
        }
    }
}
