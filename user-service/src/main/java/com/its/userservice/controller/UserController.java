package com.its.userservice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.userservice.dto.IssueResponse;
import com.its.userservice.dto.LoginRequest;
import com.its.userservice.dto.UserRequest;
import com.its.userservice.dto.UserResponse;
import com.its.userservice.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }


    // ==========================================
    // GET ALL USERS
    // ==========================================

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        List<UserResponse> users = userService.getAllUsers();

        return ResponseEntity.ok(users);
    }


    // ==========================================
    // CREATE USER
    // ==========================================

    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody UserRequest request) {

        UserResponse response = userService.createUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // ==========================================
    // LOGIN
    // ==========================================

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(
            @Valid @RequestBody LoginRequest request) {

        UserResponse response = userService.login(request);

        return ResponseEntity.ok(response);
    }


    // ==========================================
    // GET USER BY ID
    // ==========================================

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long userId) {

        UserResponse response =
                userService.getUserById(userId);

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{userId}/issues")
    public ResponseEntity<List<IssueResponse>> getIssuesByUserId(@PathVariable Long userId){
    	return ResponseEntity.ok(
    			userService.getIssuesByUser(userId)
    			);
    }
    
    @GetMapping("/username/{username}/issues")
    public ResponseEntity<List<IssueResponse>> getIssuesByUsername(@PathVariable String username){
    	return ResponseEntity.ok(
    			userService.getIssuesByUsername(username)
    			);
    			
    }
}