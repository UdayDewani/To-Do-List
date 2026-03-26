package com.uday.To_Do_List.controller;

import com.uday.To_Do_List.dto.UserRequest;
import com.uday.To_Do_List.dto.UserResponse;
import com.uday.To_Do_List.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    UserService service;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable UUID id){
        return ResponseEntity.ok(service.getUser(id));
    }

    @PostMapping
    public ResponseEntity<UserResponse> saveUser(@Validated @RequestBody UserRequest request){
        return ResponseEntity.ok(service.saveUser(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id){
        service.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("{/id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable UUID id, @Validated @RequestBody UserRequest request){
        return ResponseEntity.ok(service.updateUser(id, request));
    }
}
