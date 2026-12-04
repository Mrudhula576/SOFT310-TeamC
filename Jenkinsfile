pipeline
{
    agent any

    options
    {
        skipDefaultCheckout()
    }

    stages
    {
        stage('Checkout')
        {
            steps
            {
                checkout scm
            }
        }

        stage('Build')
        {
            steps
            {
                dir('HVAC-System')
                {
                    sh 'chmod +x gradlew'
                    sh './gradlew clean compileJava compileTestJava'
                }
            }
        }

        stage('Test')
        {
            steps
            {
                dir('HVAC-System')
                {
                    catchError(buildResult: 'FAILURE', stageResult: 'FAILURE')
                    {
                        sh './gradlew test'
                    }
                }
            }
        }

        stage('Publish')
        {
            steps
            {
                junit 'HVAC-System/build/test-results/test/*.xml'
                archiveArtifacts artifacts: 'HVAC-System/build/reports/tests/**'
            }
        }
    }
}