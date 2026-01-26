pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'mvn3'
        nodejs 'nodeJS25'
    }

    stages {

        stage('Checkout') {
            steps {
                git 'https://github.com/patricknkollo/persistence.git'
            }
        }

        stage('Build Backend') {
            steps {
                dir('backend') {
                    sh 'mvn clean package -DskipTests'
                    sh 'mvn install'
                    echo "the job's Build ID is ${BUILD_ID}"
                }
            }
        }

        stage('Build Frontend') {
            steps {
                dir('frontend') {
                    sh 'npm install'
                    sh 'npm run build'
                }
            }
        }
    }

    post {
        success {
            echo 'Build réussi 🎉'
        }
        failure {
            echo 'Build échoué ❌'
        }
    }
}
