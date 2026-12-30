
node {
    stage('Checkout GitHub') {
        checkout scm
    }

    stage('Maven Clean') {
        dir('backend') {
            sh 'bash ./mvnw clean'
        }
    }

    stage('Maven Build') {
        dir('backend') {
            sh 'bash ./mvnw compile'
        }
    }

    stage('Maven Tests') {
        dir('backend') {
            withCredentials([
                string(credentialsId: 'mysql-password',
                       variable: 'DB_PASSWORD')
            ]) {
                sh 'bash ./mvnw test'
            }
        }
    }

    stage('SonarQube Analysis') {
        dir('backend') {
            withSonarQubeEnv('SonarQube') {
                sh '''
                    bash ./mvnw \
                    org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                    -Dsonar.projectKey=SSA7-Ayouba_djida_adam \
                    -Dsonar.projectName=SSA7-Ayouba_djida_adam
                '''
            }
        }
    }

    stage('Quality Gate') {
        timeout(time: 10, unit: 'MINUTES') {
            waitForQualityGate abortPipeline: true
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

    stage('Docker Build Backend') {
        sh '''
            docker build \
            -t ayoubadjida/ayoubadjidaadam-ssa7-gestiondesprojets:latest \
            backend
        '''
    }

    stage('Docker Build Frontend') {
        sh '''
            docker build \
            -t ayoubadjida/ayoubadjidaadam-ssa7-gestiondesprojets-frontend:latest \
            frontend
        '''
    }

    stage('Docker Push') {
        withCredentials([
            usernamePassword(
                credentialsId: 'dockerhub-credentials',
                usernameVariable: 'DOCKERHUB_USER',
                passwordVariable: 'DOCKERHUB_TOKEN'
            )
        ]) {
            sh '''
                set +x
                DOCKER_CONFIG="$(mktemp -d)"
                export DOCKER_CONFIG
                trap 'rm -rf "$DOCKER_CONFIG"' EXIT

                printf '%s' "$DOCKERHUB_TOKEN" | \
                docker login -u "$DOCKERHUB_USER" --password-stdin

                docker push ayoubadjida/ayoubadjidaadam-ssa7-gestiondesprojets:latest
		docker push ayoubadjida/ayoubadjidaadam-ssa7-gestiondesprojets-frontend:latest
            '''
        }
    }

    stage('Docker Deploy') {
        sh '''
            docker compose \
            --env-file /var/lib/jenkins/gestiondesprojets.env \
            -p devops-appgestiondesprojets \
            up -d --wait --wait-timeout 180

            docker compose \
            --env-file /var/lib/jenkins/gestiondesprojets.env \
            -p devops-appgestiondesprojets ps

            curl -fsS --retry 20 --retry-all-errors \
            --retry-delay 5 --max-time 10 \
            http://localhost:8081/entreprise/all

            curl -fsS --retry 20 --retry-all-errors \
            --retry-delay 5 --max-time 10 \
            http://localhost:4200/api/entreprise/all
        '''
    }
}

