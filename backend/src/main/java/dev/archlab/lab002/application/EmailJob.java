package dev.archlab.lab002.application;

import org.springframework.stereotype.Component;

// Developer A
@Component
public class EmailJob extends Job {

    private final EmailService emailService;

    public EmailJob(EmailService emailService) {
        this.emailService = emailService;
    }

    @Override
    protected void doWork(Long jobId) {
        emailService.sendEmail();
    }
}
