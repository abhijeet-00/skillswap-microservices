package com.skillswap.notificationservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String USER_QUEUE = "user.created.queue";
    public static final String USER_EXCHANGE = "user.exchange";
    public static final String USER_ROUTING_KEY = "user.created";

    public static final String SKILL_QUEUE = "skill.requested.queue";
    public static final String SKILL_EXCHANGE = "skill.exchange";
    public static final String SKILL_ROUTING_KEY = "skill.requested";

    public static final String STATUS_QUEUE = "status.queue";
    public static final String STATUS_EXCHANGE = "status.exchange";
    public static final String STATUS_ROUTING_KEY = "status.routing.key";

    @Bean
    public Queue userQueue() {
        return new Queue(USER_QUEUE, true);
    }

    @Bean
    public TopicExchange userExchange() {
        return new TopicExchange(USER_EXCHANGE);
    }

    @Bean
    public Binding userBinding(Queue userQueue, TopicExchange userExchange) {
        return BindingBuilder.bind(userQueue).to(userExchange).with(USER_ROUTING_KEY);
    }

    @Bean
    public Queue skillQueue() {
        return new Queue(SKILL_QUEUE, true);
    }

    @Bean
    public TopicExchange skillExchange() {
        return new TopicExchange(SKILL_EXCHANGE);
    }

    @Bean
    public Binding skillBinding(Queue skillQueue, TopicExchange skillExchange) {
        return BindingBuilder.bind(skillQueue).to(skillExchange).with(SKILL_ROUTING_KEY);
    }

    @Bean
    public Queue statusQueue() {
        return new Queue(STATUS_QUEUE);
    }

    @Bean
    public TopicExchange statusExchange() {
        return new TopicExchange(STATUS_EXCHANGE);
    }

    @Bean
    public Binding statusBinding() {
        return BindingBuilder.bind(statusQueue()).to(statusExchange()).with(STATUS_ROUTING_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
