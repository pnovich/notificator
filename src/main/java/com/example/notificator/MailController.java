package com.example.notificator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailController {

    @Autowired
    EmailService emailService;
    @GetMapping("/")
    public String defaultMapping() {
        return "service works";
    }

    @GetMapping("/send")
    public String sendMyMail() {
        String toAddress = emailService.getFromEmail();
        emailService.sendSimpleEmail(
                toAddress,
                "Привіт від Spring Boot!",
                "Це тестовий лист, надісланий через Ukr.net SMTP"
        );

        return "sent";
    }

    @GetMapping("/send-test-mail")
    public String sendTest(@RequestParam String to) {
        emailService.sendSimpleEmail(
                to,
                "Привіт від Spring Boot!",
                "Це тестовий лист, надісланий через Ukr.net SMTP"
        );
        return "Лист відправлено!";
    }
}
