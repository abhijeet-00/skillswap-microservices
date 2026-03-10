package com.skillswap.user_service.service;

import com.skillswap.user_service.config.RabbitMQConfig;
import com.skillswap.user_service.dto.UserCreatedMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RabbitMQProducer {

    private final RabbitTemplate rabbitTemplate;

    public void sendUserCreatedMessage(UserCreatedMessage userCreatedMessage) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, userCreatedMessage);
    }

}
