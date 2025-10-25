def call(String imageName, String tag = 'latest', String dockerHubUser, String dockerHubPassword) {
    echo "Pushing Docker image ${imageName}:${tag} to Docker Hub"

    // Login to Docker Hub
    def loginStatus = sh(
        script: "echo ${dockerHubPassword} | docker login -u ${dockerHubUser} --password-stdin",
        returnStatus: true
    )

    if (loginStatus != 0) {
        error "Docker Hub login failed!"
    }

    // Push the image
    def pushStatus = sh(
        script: "docker push ${imageName}:${tag}",
        returnStatus: true
    )

    if (pushStatus == 0) {
        echo "Docker image ${imageName}:${tag} pushed successfully!"
    } else {
        error "Failed to push Docker image ${imageName}:${tag}!"
    }

    // Logout from Docker Hub
    sh "docker logout"
}

