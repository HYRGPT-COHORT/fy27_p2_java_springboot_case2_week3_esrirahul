package com.its.userservice.service;

import java.util.List;

import com.its.userservice.dto.IssueResponse;
import com.its.userservice.dto.LoginRequest;
import com.its.userservice.dto.UserRequest;
import com.its.userservice.dto.UserResponse;

public interface UserService {

    UserResponse createUser(UserRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long userId);

    UserResponse login(LoginRequest request);
    
    List<IssueResponse> getIssuesByUser(Long assigneeId);
    
    List<IssueResponse> getIssuesByUsername(String username);
}