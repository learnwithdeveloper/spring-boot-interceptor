package com.spring.interceptor.controllers;

import com.spring.interceptor.models.AuthRole;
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

    @PostMapping
    @AuthRole(roles = {"ROLE_ADMIN"}, description = "This API is used to create user")
    public String createUser(@RequestBody User user) {
        System.out.println("create user controller");
        return "User Created Successfully : ".concat(user.getId());
    }
}
