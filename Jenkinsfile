pipeline {
    agent any

    environment {
        MAVEN_HOME = 'C:\\Program Files\\Apache\\Maven\\apache-maven-3.9.11'
        JAVA_HOME = 'C:\\Program Files\\Java\\jdk1.8.0_341'
        PATH = "${env.MAVEN_HOME}\\bin;${env.JAVA_HOME}\\bin;${env.PATH}"
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub...'
                git url: 'https://github.com/Sundari-Kumar/maven_project', branch: 'master'
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Maven project...'
                bat "${MAVEN_HOME}\\bin\\mvn clean compile"
            }
        }

        stage('Unit Tests') {
            steps {
                echo 'Running Maven unit tests...'
                bat "${MAVEN_HOME}\\bin\\mvn test"
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Archive Artifacts') {
            steps {
                echo 'Archiving build artifacts...'
                archiveArtifacts artifacts: 'target/*.war', fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'Build completed successfully!'
        }
        failure {
            echo 'Build failed. Check the console output for details.'
        }
    }
}
