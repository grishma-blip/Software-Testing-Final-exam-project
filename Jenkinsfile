pipeline {
    agent any

    tools {
        nodejs 'NodeJS'
        maven 'Maven'
    }

    stages {
        stage('Install & Build App') {
            steps {
                sh 'npm ci'
                sh 'npm run build'
            }
        }

        stage('Unit & Component Tests (Vitest)') {
            steps {
                sh 'npm test'
            }
        }

        stage('Selenium POM Tests & Extent Reports') {
            steps {
                sh '''
                    npm run dev -- --port 5173 &
                    DEV_PID=$!
                    sleep 5
                    cd selenium-pom
                    mvn test -DbaseUrl=http://localhost:5173 -Dheadless=true
                    TEST_STATUS=$?
                    kill $DEV_PID || true
                    exit $TEST_STATUS
                '''
            }
        }

        stage('Cypress E2E Test') {
            steps {
                sh '''
                    npm run dev -- --port 5173 &
                    DEV_PID=$!
                    sleep 5
                    npx cypress run --spec cypress/e2e/researchhub_quick_login.cy.js
                    CY_STATUS=$?
                    kill $DEV_PID || true
                    exit $CY_STATUS
                '''
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'selenium-pom/reports/**, selenium-pom/screenshots/**, selenium-pom/logs/**', allowEmptyArchive: true
        }
    }
}
