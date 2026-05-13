package com.example.emaildemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Main entry point for the emaildemo Spring Boot application.
 *
 * @SpringBootApplication enables component scanning, auto-configuration, and
 * Spring Boot's normal application startup behavior.
 *
 * @EnableScheduling tells Spring to look for methods annotated with
 * @Scheduled, such as the email task in SchedulerService.
 */
@SpringBootApplication
@EnableScheduling
public class EmaildemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmaildemoApplication.class, args);
    }
}
