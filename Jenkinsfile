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
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'
        }
    }
}
