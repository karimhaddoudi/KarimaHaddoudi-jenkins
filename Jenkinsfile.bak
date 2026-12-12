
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
