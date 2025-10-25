def call(String projectDir = '.') {
    echo "Starting OWASP Dependency-Check scan on project: ${projectDir}"

    // Run OWASP Dependency-Check
    def scanStatus = sh(
        script: "dependency-check.sh --scan ${projectDir} --format HTML --out dependency-check-report.html",
        returnStatus: true
    )

    // Archive the HTML report in Jenkins
    archiveArtifacts artifacts: 'dependency-check-report.html', allowEmptyArchive: true

    if (scanStatus == 0) {
        echo "OWASP Dependency-Check scan passed: No HIGH or CRITICAL vulnerabilities found."
    } else {
        error "OWASP Dependency-Check scan failed: HIGH or CRITICAL vulnerabilities found!"
    }

    echo "OWASP scan completed."
}

