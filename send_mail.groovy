def call(String subject = '', String body = '', String recipients = '') {
    if (!recipients) {
        error "Recipients list is required!"
    }

    echo "Sending email to: ${recipients}"

    // Jenkins Email Extension plugin ka use
    mail(
        to: recipients,
        subject: subject ?: "Jenkins Pipeline Notification",
        body: body ?: "The Jenkins pipeline has completed. Check console output for details."
    )

    echo "Email sent successfully to ${recipients}"
}

