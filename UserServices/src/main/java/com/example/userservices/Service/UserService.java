package com.example.userservices.Service;

import com.example.userservices.Entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final RabbitTemplate rabbitTemplate;
    public ResponseEntity<?> register(User user)
    {
        User newUser = new User();
        newUser.setAge(user.getAge());
        newUser.setEmail(user.getEmail());
        newUser.setUsername(user.getUsername());

        log.info(String.format("Send Email for this User -> %s",user.toString() ));

        rabbitTemplate.convertAndSend("exchange","email_routing_key",user);

        return ResponseEntity.ok(Map.of(
                "username",user.getUsername(),
                "age",user.getAge(),
                "email",user.getEmail()
        ));
    }
}
