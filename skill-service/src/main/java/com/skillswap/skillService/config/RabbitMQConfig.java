package com.skillswap.skillService.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String SKILL_QUEUE = "skill.requested.queue";
    public static final String EXCHANGE = "skill.exchange";
    public static final String ROUTING_KEY = "skill.requested";

    public static final String STATUS_QUEUE = "status.queue";
    public static final String STATUS_EXCHANGE = "status.exchange";
    public static final String STATUS_ROUTING_KEY = "status.routing.key";


    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public Queue queue() {
        return new Queue(SKILL_QUEUE);
    }

    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Binding binding(Queue queue, TopicExchange topicExchange) {
        return BindingBuilder.bind(queue).to(topicExchange).with(ROUTING_KEY);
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

}
