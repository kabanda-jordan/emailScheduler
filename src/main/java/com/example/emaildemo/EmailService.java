package com.example.emaildemo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * Service class responsible only for building and sending email messages.
 * Keeping email code here makes the scheduler small and easier to test.
 */
@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;
    private final String senderEmail;
    private final String appPassword;
    private final String teacherEmail;

    public EmailService(
            JavaMailSender mailSender,
            @Value("${spring.mail.username}") String senderEmail,
            @Value("${spring.mail.password}") String appPassword,
            @Value("${app.teacher.email}") String teacherEmail) {
        this.mailSender = mailSender;
        this.senderEmail = senderEmail;
        this.appPassword = appPassword;
        this.teacherEmail = teacherEmail;
    }

    /**
     * Sends a simple plain-text email to the configured teacher email address.
     *
     * @param subject the email subject line
     * @param body the plain-text email body
     * @return true when the message was accepted by JavaMailSender; false when
     *         validation fails or the SMTP server rejects the message
     */
    public boolean sendSimpleEmail(String subject, String body) {
        if (!isConfigured()) {
            log.warn("Email was not sent because Gmail credentials or teacher email are still placeholders.");
            return false;
        }

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail);
        message.setTo(teacherEmail);
        message.setSubject(subject);
        message.setText(body);

        try {
            mailSender.send(message);
            log.info("Email sent successfully to {}", teacherEmail);
            return true;
        } catch (MailException ex) {
            log.error("Failed to send email to {}. Check Gmail SMTP settings and App Password.", teacherEmail, ex);
            return false;
        }
    }

    /**
     * Prevents the scheduler from repeatedly trying to log in with placeholder
     * values. Replace these placeholders in application.properties before
     * expecting real email delivery.
     */
    private boolean isConfigured() {
        return StringUtils.hasText(senderEmail)
                && StringUtils.hasText(appPassword)
                && StringUtils.hasText(teacherEmail)
                && !"YOUR_GMAIL".equalsIgnoreCase(senderEmail)
                && !"YOUR_APP_PASSWORD".equalsIgnoreCase(appPassword)
                && !"teacher@example.com".equalsIgnoreCase(teacherEmail);
    }
}
