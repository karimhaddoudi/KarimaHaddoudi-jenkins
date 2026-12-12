pipeline {
    agent any

    tools {
        maven 'M2_HOME'
        jdk 'JAVA_HOME'
    }

    environment {
        DOCKERHUB_USER = 'karimahaddoudi'
        IMAGE_BACKEND  = "${DOCKERHUB_USER}/backend"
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
        // ANCIENNE VERSION (conservée pour la démonstration) :
        // build Docker local avant le passage à Kubernetes
        stage('Docker Backend') {
            steps {
                dir('backend') {
                    sh 'docker build -t spring-backend:1.0 .'
                }
            }
        }
        */

        // 6. Construction de l'image Docker à partir du Dockerfile
        stage('Docker Build Backend') {
            steps {
                sh 'docker build -t $IMAGE_BACKEND:$BUILD_NUMBER -t $IMAGE_BACKEND:latest backend'
            }
        }

        // 7. Publication sur Docker Hub
        stage('Docker Push Backend') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'DockerhubToken',
                                 usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh '''
                        echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                        docker push $IMAGE_BACKEND:$BUILD_NUMBER
                        docker push $IMAGE_BACKEND:latest
                    '''
                }
            }
        }

        // 8. Déploiement Kubernetes avec l'image de Docker Hub
        stage('Deploy Kubernetes') {
            steps {
                sh '''
                    kubectl apply -f k8s-app/namespace.yaml
                    kubectl apply -f k8s-app/mysql/
                    kubectl rollout status deployment/mysql -n devops --timeout=420s
                    kubectl apply -f k8s-app/backend/configmap.yaml -f k8s-app/backend/service.yaml
                    sed "s#image: spring-backend:1.0#image: $IMAGE_BACKEND:$BUILD_NUMBER#" k8s-app/backend/deployment.yaml | kubectl apply -f -
                '''
            }
        }

        // 9. Vérification du déploiement (test dans le cluster)

        // 9. Vérification du déploiement Kubernetes
        stage('Verify Deployment') {
            steps {
                sh '''
                    kubectl rollout status deployment/spring-backend -n devops --timeout=300s
                    kubectl get pods,svc,pvc -n devops

                    POD=smoke-backend-$BUILD_NUMBER

                    kubectl run $POD \
                      --restart=Never \
                      -n devops \
                      --image=curlimages/curl \
                      --command -- sh -c '
                        code=$(curl -sS --max-time 15 -o /dev/null -w "%{http_code}" http://spring-backend:8080/entreprise/all)
                        echo "Backend /entreprise/all : HTTP $code"
                        case "$code" in
                          2*) exit 0 ;;
                          *) exit 1 ;;
                        esac
                      '

                    kubectl wait --for=jsonpath='{.status.phase}'=Succeeded pod/$POD -n devops --timeout=90s

                    kubectl logs $POD -n devops

                    kubectl delete pod $POD -n devops
                '''
            }
        }

    }
    // Gestion des résultats du pipeline
    post {
        success {
            echo 'Backend : build, tests, JaCoCo, SonarQube, Quality Gate, image Docker Hub et déploiement Kubernetes réussis.'
        }

        failure {
            echo 'Pipeline backend échoué : voir le stage en rouge.'
        }

        aborted {
            echo 'Pipeline backend interrompu.'
        }
    }
}
