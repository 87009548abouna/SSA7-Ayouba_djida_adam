node {

    stage('Checkout GitHub') {
        checkout scm
    }

    stage('Maven Clean') {
        dir('backend') {
            sh 'bash ./mvnw clean'
        }
    }

    stage('Maven Install') {
        dir('backend') {
            withCredentials([
                string(credentialsId: 'mysql-password',
                       variable: 'DB_PASSWORD')
            ]) {
                sh 'bash ./mvnw install'
            }
        }
    }

    stage('Maven Package') {
        dir('backend') {
            sh 'bash ./mvnw package -DskipTests'
        }
    }

    stage('Archive JAR') {
        archiveArtifacts artifacts: 'backend/target/*.jar',
                         fingerprint: true
    }

    stage('SonarQube Analysis') {
        dir('backend') {
            withSonarQubeEnv('SonarQube') {
                sh '''
                    bash ./mvnw \
                    org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                    -Dsonar.projectKey=SSA7-Ayouba_djida_adam \
                    -Dsonar.projectName=SSA7-Ayouba_djida_adam \
                    -Dsonar.qualitygate.wait=true \
                    -Dsonar.qualitygate.timeout=600
                '''
            }
        }
    }
}
