package com.example.userservices.Service;

import com.example.userservices.Entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisUserService {

    private final RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "USER";

    // CREATE
    public User saveUser(User user) {
        String redisKey = KEY + ":" + user.getId();

        redisTemplate.opsForValue().set(redisKey, user, 10, TimeUnit.MINUTES);

        return user;
    }

    // READ
    public User getUser(Long id) {
        String redisKey = KEY + ":" + id;

        return (User) redisTemplate.opsForValue().get(redisKey);
    }

    public User updateUser(User user) {
        String redisKey = KEY + ":" + user.getId();

        redisTemplate.opsForValue().set(redisKey, user);

        return user;
    }

    // DELETE
    public void deleteUser(Long id) {
        String redisKey = KEY + ":" + id;

        redisTemplate.delete(redisKey);
    }
}