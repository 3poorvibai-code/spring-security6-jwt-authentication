package com.example.jwtsecurity.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @GetMapping("/profile")
    public Map<String, String> profile() {
        return Map.of("message", "You accessed a protected USER endpoint.");
    }
}
