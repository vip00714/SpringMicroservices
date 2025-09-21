package com.project.userService.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.userService.entity.UserEntity;
import com.project.userService.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/saveuser")
    public ResponseEntity<UserEntity> saveUser(@RequestBody UserEntity inputJson) {

        UserEntity user = userService.saveUser(inputJson);

        return ResponseEntity.ok(user);

    }


    @GetMapping("/getuser/{userId}")
    public ResponseEntity <Optional<UserEntity>> getUser(@PathVariable Integer userId) {

        Optional<UserEntity> user = userService.getUserById(userId);

        return ResponseEntity.status(200).body(user);

    }





}
