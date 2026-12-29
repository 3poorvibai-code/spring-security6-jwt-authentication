package com.example.jwtsecurity.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @GetMapping("/dashboard")
    public Map<String, String> dashboard() {
        return Map.of("message", "You accessed the ADMIN endpoint.");
    }
}
