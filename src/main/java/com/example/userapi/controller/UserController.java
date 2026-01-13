package com.example.userapi.controller;

import com.example.userapi.entity.user;
import com.example.userapi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<user> createUser(@Valid @RequestBody user user) {
        return new ResponseEntity<>(
                service.createUser(user),
                HttpStatus.CREATED
        );
    }
}



