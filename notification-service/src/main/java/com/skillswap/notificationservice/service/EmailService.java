package com.skillswap.notificationservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender javaMailSender;

    public void sendJoiningMail(String toMail, String userName) {
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(toMail);
        simpleMailMessage.setSubject("Welcome to Skill Swap");
        simpleMailMessage.setText("Hi "+ userName + "! Thanks for joining skill swap");
        log.info("Sending Mail....");
        javaMailSender.send(simpleMailMessage);
        log.info("Mail has been sent");
    }

    public void sendMail(String toMail, String subject, String body) {
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(toMail);
        simpleMailMessage.setSubject(subject);
        simpleMailMessage.setText(body);
        log.info("Sending skill request mail...");
        javaMailSender.send(simpleMailMessage);
        log.info("Mail has been sent");
    }
}
