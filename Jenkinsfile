pipeline {
    agent any

    tools {
        maven 'M2_HOME'
        jdk 'JAVA_HOME'
    }

    stages {
        stage('Checkout Git') {
            steps {
                git branch: 'master',
                    credentialsId: 'github-creds',
                    url: 'https://github.com/karimhaddoudi/KarimaHaddoudi-jenkins.git'
            }
        }

        stage('Build') {
            steps {
                dir('backend') {

                sh 'mvn compile'
}
            }
        }
    }

    post {
        success {
            echo 'Build réussi !'
        }
        failure {
            echo 'Échec du build.'
        }
    }
}
