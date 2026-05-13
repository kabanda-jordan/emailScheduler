package com.example.emaildemo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Runs background jobs for the application.
 *
 * This class is discovered automatically because it is annotated with @Service
 * and is inside the com.example.emaildemo package scanned by Spring Boot.
 */
@Service
public class SchedulerService {

    private static final Logger log = LoggerFactory.getLogger(SchedulerService.class);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final EmailService emailService;

    public SchedulerService(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Sends an email every 10 seconds.
     *
     * fixedRate = 10000 means Spring starts this method every 10,000
     * milliseconds, measured from the start time of the previous execution.
     */
    @Scheduled(fixedRate = 10000)
    public void sendEmailEveryTenSeconds() {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String subject = "Scheduled Email from Spring Boot";
        String body = "Hello Teacher,\n\nThis is an automatic email from the emaildemo Spring Boot application.\n"
                + "Sent at: " + timestamp + "\n\nRegards,\nemaildemo";

        log.info("Scheduled email task started at {}", timestamp);
        boolean sent = emailService.sendSimpleEmail(subject, body);

        if (sent) {
            log.info("Scheduled email task finished successfully.");
        } else {
            log.warn("Scheduled email task finished without sending an email.");
        }
    }
}
