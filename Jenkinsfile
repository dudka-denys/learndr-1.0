pipeline {
    agent any

    stages {
        stage('Build and SonarQube analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh '''
                mvn clean verify \
                  org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                  -Dsonar.projectKey=learndr
            '''
                }
            }
        }
        stage('Build Docker image') {
            steps {
                sh 'docker build -t dendrr/learndr:latest .'
                sh 'docker push dendrr/learndr:latest'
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
