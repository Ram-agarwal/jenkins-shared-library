def call(String projectDir = '.', String sonarProjectKey = '', String sonarProjectName = '', String sonarHostUrl = '', String sonarToken = '') {
    echo "Starting SonarQube scan for project: ${projectDir}"

    if (!sonarProjectKey || !sonarHostUrl || !sonarToken) {
        error "SonarQube project key, host URL, and token must be provided!"
    }

    // Run SonarQube scanner
    sh """
        sonar-scanner \
        -Dsonar.projectKey=${sonarProjectKey} \
        -Dsonar.projectName='${sonarProjectName ?: sonarProjectKey}' \
        -Dsonar.sources=${projectDir} \
        -Dsonar.host.url=${sonarHostUrl} \
        -Dsonar.login=${sonarToken}
    """

    echo "SonarQube scan completed for project: ${projectDir}"
}

