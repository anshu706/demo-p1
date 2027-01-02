pipeline {
    agent any

    environment {
        IMAGE_NAME = "demo-java-app"
        IMAGE_TAG = "${BUILD_NUMBER}"
        CONTAINER_NAME = "demo-java-container"
        HOST_PORT = "8081"
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }

        stage('Compile') {
            steps { sh 'mkdir -p out && javac -d out src/*.java' }
        }

        stage('Test') {
            steps { sh 'java -cp out HelloWorldTest' }
        }

        stage('Package JAR') {
            steps {
                sh 'mkdir -p build && jar cfe build/hello-java.jar HelloWorld -C out . -C . index.html'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t $IMAGE_NAME:$IMAGE_TAG -t $IMAGE_NAME:latest .'
            }
        }

        stage('Deploy') {
            steps {
                sh ''' 
                    docker rm -f $CONTAINER_NAME || true
                    docker run -d --name $CONTAINER_NAME -p $HOST_PORT:8000 $IMAGE_NAME:latest
                '''
            }
        }
    }

    post {
        success { echo "Deployed. Open http://localhost:${HOST_PORT}" }
        failure { echo "Pipeline failed. Check Console Output." }
    }
}
