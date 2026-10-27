pipeline {
    agent any

    stages {
        stage('Build and SonarQube analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh '''
                    set -e
                    chmod +x mvnw
                    ./mvnw --batch-mode clean verify \
                      org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                      -Dsonar.host.url=http://localhost:9000 \
                      -Dsonar.projectKey=denys-java-backend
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
