pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'mvn3'
        nodejs 'nodeJS25'
    }

    stages {
        stage('Build Backend') {
            steps {
                    bat 'mvn clean package -DskipTests'
                    bat 'mvn install'
                    echo "the job's Build ID is ${BUILD_ID}"
            }
        }

/*         stage('Build Frontend') {
            steps {
                dir('frontend') {
                    bat 'npm install'
                    bat 'npm run build'
                }
            }
        } */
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
