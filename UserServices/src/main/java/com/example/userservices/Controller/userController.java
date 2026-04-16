package com.example.userservices.Controller;

import com.example.userservices.Entity.User;
import com.example.userservices.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class userController {
    @Autowired
    private UserService userService;

    @PostMapping("register")
    public ResponseEntity<?> reg(@RequestBody User user)
    {
        return userService.register(user);
    }
}
