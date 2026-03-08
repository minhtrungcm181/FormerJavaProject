package com.example.demo.util;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
public class EmailSenderUtil {
    private static final String EMAIL_HOST = "m";

    // @Autowired
    private JavaMailSender javaMailSender;

    public void sendTestMail (String to, String subject, String content) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(content);
        message.setFrom(EMAIL_HOST);
        try {
            javaMailSender.send(message);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void sendEmailTemplate (String to, String subject, String content) {
        try {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            Resource resource = new ClassPathResource("/templates/email/email-template.html");
            String htmlContent = new String(resource.getInputStream().readAllBytes());

            helper.setFrom(EMAIL_HOST);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);

            javaMailSender.send(message);
        }catch (Exception e)  {
            throw new RuntimeException(e);
        }
    }

}
