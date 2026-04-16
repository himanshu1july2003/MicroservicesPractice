package com.example.emailservices.MVC;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class EmailConsumer {

    private final EmailService emailService;

    @RabbitListener(queues = "email_queue")
    public void consume(User user) {

        log.info("Received message from queue: {}", user);

        emailService.sendEmail(user);
    }
}
