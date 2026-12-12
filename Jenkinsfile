
pipeline {
    agent any

    tools {
        maven 'M2_HOME'
        jdk 'JAVA_HOME'
    }

    stages {

        // 1. Récupération du projet GitHub
        stage('GIT') {
            steps {
                git branch: 'master',
                    credentialsId: 'github-creds',
                    url: 'https://github.com/karimhaddoudi/KarimaHaddoudi-jenkins.git'
            }
        }

        // 2. Compilation et tests unitaires
        stage('Build & Tests Backend') {
            steps {
                dir('backend') {
                    sh 'mvn -B clean verify'
                }
            }
            post {
                always {
                    junit testResults: 'backend/target/surefire-reports/*.xml',
                          allowEmptyResults: true

                    archiveArtifacts artifacts: 'backend/target/site/jacoco/**/*',
                                     allowEmptyArchive: true,
                                     fingerprint: true
                }
            }
        }

        // 3. Analyse SonarQube
        stage('SonarQube Backend') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        withCredentials([
                            string(
                                credentialsId: 'key',
                                variable: 'SONAR_TOKEN'
                            )
                        ]) {
                            sh '''
                                mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar \
                                  -Dsonar.host.url=$SONAR_HOST_URL \
                                  -Dsonar.token=$SONAR_TOKEN \
                                  -Dsonar.projectKey=Devops-Gestion-Projet \
                                  -Dsonar.projectName=Devops-Gestion-Projet \
                                  -Dsonar.sources=src/main/java \
                                  -Dsonar.tests=src/test/java \
                                  -Dsonar.java.binaries=target/classes \
                                  -Dsonar.junit.reportPaths=target/surefire-reports \
                                  -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                            '''
                        }
                    }
                }
            }
        }

        // 4. Vérification du Quality Gate
        stage('Quality Gate Backend') {
            steps {
                timeout(time: 10, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        // 5. Génération du package JAR
        stage('Package Backend') {
            steps {
                dir('backend') {
                    sh 'mvn -B package -DskipTests'

                    archiveArtifacts artifacts: 'target/*.jar',
                                     fingerprint: true
                }
            }
        }
        /*
        // 6. Construction de l'image Docker (désactivée selon le TP)
        stage('Docker Backend') {
            steps {
                dir('backend') {
                    sh 'docker build -t spring-backend:1.0 .'
                }
            }
        }

        stage('Deploy Kubernetes') {
            steps {
                sh '''
                    kubectl apply -f k8s-app/namespace.yaml
                    kubectl apply -f k8s-app/mysql/
                    kubectl rollout status deployment/mysql -n devops --timeout=180s
                    kubectl apply -f k8s-app/backend/
                    kubectl rollout restart deployment/backend -n devops
                    kubectl rollout status deployment/backend -n devops --timeout=180s
                    kubectl get pods,svc -n devops
                '''
            }
        }

        stage('Docker Build Backend') {
            environment { IMAGE = "TON_VRAI_PSEUDO/spring-backend" }
            steps { sh 'docker build -t $IMAGE:$BUILD_NUMBER -t $IMAGE:latest backend' }
        }
        stage('Docker Push Backend') {
            environment { IMAGE = "TON_VRAI_PSEUDO/spring-backend" }
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                 usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh '''echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                          docker push $IMAGE:$BUILD_NUMBER
                          docker push $IMAGE:latest'''
                }
            }
        }
        stage('Deploy Kubernetes') {
            environment { IMAGE = "TON_VRAI_PSEUDO/spring-backend" }
            steps {
                sh '''
                    kubectl apply -f k8s-app/namespace.yaml
                    kubectl apply -f k8s-app/mysql/
                    kubectl rollout status deployment/mysql -n devops --timeout=180s
                    kubectl apply -f k8s-app/backend/configmap.yaml -f k8s-app/backend/service.yaml
                    sed "s#image: spring-backend:1.0#image: $IMAGE:$BUILD_NUMBER#" k8s-app/backend/deployment.yaml | kubectl apply -f -
                '''
            }
        }
        stage('Verify Deployment') {
            steps {
                sh '''
                    kubectl rollout status deployment/spring-backend -n devops --timeout=240s
                    kubectl get pods,svc,pvc -n devops
                    kubectl run smoke-$BUILD_NUMBER --rm -i --restart=Never -n devops --image=curlimages/curl --                       sh -c 'code=$(curl -s -o /dev/null -w "%{http_code}" http://spring-backend:8080/); echo "HTTP $code"; [ "$code" != "000" ]'
                '''
            }
        }


        */

    }

    // Gestion des résultats du pipeline
    post {
        success {
            echo 'Backend : build, tests, JaCoCo, SonarQube, Quality Gate et package réussis.'
        }

        failure {
            echo 'Pipeline backend échoué : build, tests, SonarQube ou Quality Gate.'
        }

        aborted {
            echo 'Pipeline backend interrompu.'
        }
    }
}
