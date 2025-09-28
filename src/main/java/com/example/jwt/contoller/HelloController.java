package com.example.jwt.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(Authentication authentication) {
        String user = (authentication != null) ? authentication.getName() : "anonymous";
        return "Hello, secured with JWT! Current user: " + user;
    }
}
