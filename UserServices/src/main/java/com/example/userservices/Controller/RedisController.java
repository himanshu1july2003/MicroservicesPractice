package com.example.userservices.Controller;

import com.example.userservices.Entity.User;
import com.example.userservices.Service.RedisUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis/user")
@RequiredArgsConstructor
public class RedisController {

    private final RedisUserService redisUserService;

    @PostMapping
    public User save(@RequestBody User user) {
        return redisUserService.saveUser(user);
    }

    @GetMapping("/{id}")
    public User get(@PathVariable Long id) {
        return redisUserService.getUser(id);
    }

    @PutMapping
    public User update(@RequestBody User user) {
        return redisUserService.updateUser(user);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        redisUserService.deleteUser(id);
        return "Deleted";
    }
}