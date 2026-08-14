package com.its.userservice.dto;

import com.its.userservice.entity.UserRole;

public class UserResponse {

    private Long userId;

    private String name;

    private String email;

    private String profile;

    private UserRole role;


    public UserResponse() {
    }


    public UserResponse(
            Long userId,
            String name,
            String email,
            String profile,
            UserRole role) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.profile = profile;
        this.role = role;
    }


    public Long getUserId() {
        return userId;
    }


    public void setUserId(Long userId) {
        this.userId = userId;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getProfile() {
        return profile;
    }


    public void setProfile(String profile) {
        this.profile = profile;
    }


    public UserRole getRole() {
        return role;
    }


    public void setRole(UserRole role) {
        this.role = role;
    }
}