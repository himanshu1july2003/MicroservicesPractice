package com.example.emailservices.MVC;

import lombok.Data;

@Data
public class User {
    private Long id;
    private String username;
    private int age;
    private String email;
}