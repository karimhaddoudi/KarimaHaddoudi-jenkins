pipeline {
    agent any

    tools {
        maven 'M2_HOME'
        jdk 'JAVA_HOME'
    }

    stages {

        stage('GIT') {
            steps {
                git branch: 'master',
                    credentialsId: 'github-creds',
                    url: 'https://github.com/karimhaddoudi/KarimaHaddoudi-jenkins.git'
            }
        }

        stage('Build') {
            steps {
                dir('backend') {
                    sh 'mvn clean verify'
                    sh 'test -s target/site/jacoco/jacoco.xml'
                }
            }
        }

        stage('Tests') {
            steps {
                echo 'Les tests ont été exécutés pendant mvn clean verify.'
            }
            post {
                always {
                    junit 'backend/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh '''
mvn -B clean verify \
  org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar \
  -Dsonar.projectKey=Devops-Gestion-Projet \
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

        stage('Quality Gate') {
            steps {
                timeout(time: 10, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                dir('backend') {
                    archiveArtifacts artifacts: 'target/*.jar',
                                     fingerprint: true
                }
            }
        }
    }

    post {
        success {
            echo 'Build, Tests, SonarQube, Quality Gate et Package réussis.'
        }
        failure {
            echo 'Pipeline échoué : consulter le stage en erreur.'
        }
        aborted {
            echo 'Pipeline interrompu.'
        }
    }
}
