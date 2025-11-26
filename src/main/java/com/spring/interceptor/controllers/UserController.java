package com.spring.interceptor.controllers;

import com.spring.interceptor.interceptors.Auditable;
import com.spring.interceptor.models.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping
    public List<User> getAllUser() {
        return List.of(new User("1", "Alex"));
    }

    @PostMapping("/{id}")
    @Auditable(event = "Create User Activity")
    public String createUser(@PathVariable String id) {
        System.out.println("create user controller");
        return "User Created Successfully : ".concat(id);
    }
}
