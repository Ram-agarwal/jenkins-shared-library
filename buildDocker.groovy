def call(String composeFile = 'docker-compose.yml', String projectName = 'my-app') {
    echo "Starting Docker Compose build for project: ${projectName} using file: ${composeFile}"

    // Build Docker images using docker-compose
    def status = sh(
        script: "docker-compose -f ${composeFile} build",
        returnStatus: true
    )

    if (status == 0) {
        echo "Docker Compose build completed successfully for ${projectName}."
    } else {
        error "Docker Compose build failed for ${projectName}!"
    }
}

