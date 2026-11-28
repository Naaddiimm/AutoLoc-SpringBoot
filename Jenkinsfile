
pipeline {
    agent any
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Naaddiimm/AutoLoc-SpringBoot.git'
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        stage('Unit Tests') {
            steps {
                sh 'mvn test'
            }
        }
        stage('Package') {
            steps {
                sh 'mvn package'
            }
        }
    }
    post {
        failure {
            echo 'La construction a échoué !'
            // La configuration email sera ajoutée ensuite.
        }
        success {
            echo 'Construction réussie !'
        }
    }
}
