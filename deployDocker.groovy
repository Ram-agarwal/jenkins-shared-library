def call(String composeFile = 'docker-compose.yml', String projectName = 'my-app', String env = 'dev') {
    echo "Deploying Docker project: ${projectName} using compose file: ${composeFile} in ${env} environment"

    // Deploy Docker containers using docker-compose
    def status = sh(
        script: "docker-compose -f ${composeFile} up -d",
        returnStatus: true
    )

    if (status == 0) {
        echo "Docker Compose deployment completed successfully for ${projectName}."
    } else {
        error "Docker Compose deployment failed for ${projectName}!"
    }
}

