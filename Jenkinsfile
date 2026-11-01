pipeline {
    agent any

    stages {
        stage('Build and SonarQube analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh '''
                    set -e
                    chmod +x mvnw
                    ./mvnw --batch-mode clean verify
                    '''
                // \
                //   org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                //   -Dsonar.host.url=http://localhost:9000 \
                //   -Dsonar.projectKey=denys-java-backend
                }
            }
        }

        stage('Build Docker image') {
            steps {
                sh 'docker build -t dendrr/learnya:$BUILD_NUMBER .'
            }
        }
        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
            credentialsId: 'dockerhub-dendrr',
            usernameVariable: 'DOCKERHUB_USER',
            passwordVariable: 'DOCKERHUB_TOKEN'
                            )]) {
                    sh '''
                set +x

                export DOCKER_CONFIG="$(mktemp -d)"
                trap 'rm -rf "$DOCKER_CONFIG"' EXIT

                printf '%s' "$DOCKERHUB_TOKEN" |
                    docker login \
                        --username "$DOCKERHUB_USER" \
                        --password-stdin

                docker push "dendrr/learnya:$BUILD_NUMBER"
            '''
                            }
            }
        }
        stage('Pull from Docker hub and run') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-dendrr',
                    usernameVariable: 'DOCKERHUB_USER',
                    passwordVariable: 'DOCKERHUB_TOKEN'
                )])
                {
                    sh '''
                set +x
                export DOCKER_CONFIG="$(mktemp -d)"
                trap 'rm -rf "$DOCKER_CONFIG"' EXIT

                printf '%s' "$DOCKERHUB_TOKEN" |
                    docker login \
                        --username "$DOCKERHUB_USER" \
                        --password-stdin

                docker pull dendrr/learnya:$BUILD_NUMBER
                if docker container inspect learnya-backend >/dev/null 2>&1; then
                    docker rm -f learnya-backend
                fi
                set -x
                docker run -d \
                --name learnya-backend \
                --network learnya-net \
                -p 8081:8081 \
                -e SPRING_DATASOURCE_URL=jdbc:postgresql://pg-learndr:5432/learndrdb \
                -e SPRING_DATASOURCE_USERNAME=postgres \
                -e SPRING_DATASOURCE_PASSWORD=postgres \
                "dendrr/learnya:$BUILD_NUMBER"
                '''
                // docker run --name learnya-backend \
                // -d \
                // -p 8081:8081 \
                // dendrr/learnya:$BUILD_NUMBER
                }
            }
        }}

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'
        }
    }
}
