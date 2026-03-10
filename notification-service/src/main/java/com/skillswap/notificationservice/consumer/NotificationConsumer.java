package com.skillswap.notificationservice.consumer;

import com.skillswap.notificationservice.dto.SkillRequestMessage;
import com.skillswap.notificationservice.dto.StatusMessage;
import com.skillswap.notificationservice.dto.UserCreatedMessage;
import com.skillswap.notificationservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationConsumer {

    private final EmailService emailService;

    @RabbitListener(queues = "user.created.queue")
    public void consume(UserCreatedMessage userCreatedMessage) {
        log.info("Message Consumed {}", userCreatedMessage);
        emailService.sendJoiningMail(userCreatedMessage.getEmail(), userCreatedMessage.getUserName());
    }

    @RabbitListener(queues = "skill.requested.queue")
    public void handleSkillRequest(SkillRequestMessage skillRequestMessage) {
        String body = String.format("""
                Hello %s,
                You have a new skill request for: %s
                User ID %d has requested to learn this skill from you.
                Log in to Skill Swap to accept/reject.
                """, skillRequestMessage.getUsername(), skillRequestMessage.getSkillName(), skillRequestMessage.getFromUserId());
        String subject = "New Skill Request - SkillSwap";
        emailService.sendMail(skillRequestMessage.getToEmail(), subject, body);
    }

    @RabbitListener(queues = "status.queue")
    public void handleRequestStatus(StatusMessage message) {
        emailService.sendMail(message.getToEmail(), message.getSubject(), message.getBody());
    }
}
