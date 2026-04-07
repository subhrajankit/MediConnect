package com.example.doctorscarespringbootapplication.controller.api;

import com.example.doctorscarespringbootapplication.configuration.emailSender.EmailSenderServiceJava;
import com.example.doctorscarespringbootapplication.dto.ContactFormRequest;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
public class ContactApiController {

    private final EmailSenderServiceJava emailSenderServiceJava;

    @Value("${app.contact.inbox:}")
    private String contactInbox;

    @Value("${spring.mail.username:}")
    private String mailUsername;

    public ContactApiController(EmailSenderServiceJava emailSenderServiceJava) {
        this.emailSenderServiceJava = emailSenderServiceJava;
    }

    @PostMapping
    public ResponseEntity<?> submit(@Valid @RequestBody ContactFormRequest body) {
        String inbox = StringUtils.hasText(contactInbox) ? contactInbox.trim() : mailUsername;
        if (!StringUtils.hasText(inbox)) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(Map.of("error", "Contact email is not configured. Set app.contact.inbox or spring.mail.username."));
        }
        if (!StringUtils.hasText(mailUsername)) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(Map.of("error", "Mail is not configured. Set spring.mail.username and spring.mail.password."));
        }
        try {
            emailSenderServiceJava.sendContactFormEmail(
                    inbox,
                    body.getName().trim(),
                    body.getEmail().trim(),
                    body.getMessage().trim()
            );
            return ResponseEntity.ok(Map.of("ok", true, "message", "Your message was sent."));
        } catch (MessagingException e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body(Map.of("error", "Could not send email. Check mail settings."));
        }
    }
}
