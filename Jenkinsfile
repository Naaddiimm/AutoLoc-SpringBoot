
pipeline {
    agent any
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }
    environment {
            SPRING_DATASOURCE_URL = 'jdbc:mysql://10.0.2.2:3306/autoloc_db'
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
        }
        success {
            echo 'Construction réussie !'
        }
    }
}
