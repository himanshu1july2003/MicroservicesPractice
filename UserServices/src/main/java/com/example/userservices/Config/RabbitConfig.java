package com.example.userservices.Config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    @Bean
    public MessageConverter messageConverter()
    {
        return new JacksonJsonMessageConverter();
    }
    @Bean
    public Queue queue()
    {
        return new Queue("email_queue");
    }
    @Bean
    public TopicExchange exchange()
    {
        return new TopicExchange("exchange");
    }
    @Bean
    public Binding binding()
    {
        return BindingBuilder
                .bind(queue())
                .to(exchange())
                .with("email_routing_key");

    }
}
