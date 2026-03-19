package com.example.demo.Controller;  // ← Совпадает с путем!

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping
    public String getUsers() {
        return "Hello from Spring Boot!";
    }
}