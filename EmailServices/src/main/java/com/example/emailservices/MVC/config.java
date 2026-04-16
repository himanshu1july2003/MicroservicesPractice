package com.example.emailservices.MVC;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class config {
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

}
