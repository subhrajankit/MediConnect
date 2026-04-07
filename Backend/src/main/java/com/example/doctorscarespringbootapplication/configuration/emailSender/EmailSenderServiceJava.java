package com.example.doctorscarespringbootapplication.configuration.emailSender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailSenderServiceJava {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${spring.mail.username:doctorscaremail@gmail.com}")
    private String fromAddress;

    public void sendEmail(String toEmail,
                          String subject,
                          String body) throws MessagingException {
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom(fromAddress);
        helper.setTo(toEmail);
        helper.setSubject(subject);
        helper.setText(body, true);
        javaMailSender.send(message);
        System.out.println("Mail Send...");
    }

    /**
     * Sends a plain-text contact form submission to the site inbox. Reply-To is set to the visitor.
     */
    public void sendContactFormEmail(String inboxEmail, String visitorName, String visitorEmail, String messageText)
            throws MessagingException {
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
        helper.setFrom(fromAddress);
        helper.setTo(inboxEmail);
        helper.setReplyTo(visitorEmail);
        helper.setSubject("Doctors Care — Contact form: " + visitorName);
        String body = "You received a message from the website contact form.\n\n"
                + "Name: " + visitorName + "\n"
                + "Email: " + visitorEmail + "\n\n"
                + "Message:\n" + messageText;
        helper.setText(body, false);
        javaMailSender.send(message);
    }
}

