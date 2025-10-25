def call(String imageName) {
    echo "Starting Trivy scan for image: ${imageName}"

    // Run Trivy scan on the Docker image
    def scanStatus = sh(
        script: "trivy image --severity HIGH,CRITICAL --no-progress ${imageName}",
        returnStatus: true
    )

    if (scanStatus == 0) {
        echo "Trivy scan passed: No HIGH or CRITICAL vulnerabilities found in ${imageName}."
    } else {
        error "Trivy scan failed: HIGH or CRITICAL vulnerabilities found in ${imageName}!"
    }
}

