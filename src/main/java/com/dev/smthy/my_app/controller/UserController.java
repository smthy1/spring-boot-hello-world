package com.dev.smthy.my_app.controller;

import com.dev.smthy.my_app.infrastructure.entity.User;
import com.dev.smthy.my_app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.register(user));
    }

    @GetMapping
    public ResponseEntity<User> findUserByEmail(@RequestParam String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<String> deleteUserByEmail(@RequestParam String email) {
        return ResponseEntity.ok(userService.deleteByEmail(email));
    }

    @PutMapping
    public ResponseEntity<String> updateUserById(@RequestParam String id,
                                                 @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUserById(id, user));
    }
}
