package com.its.userservice.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.its.userservice.client.IssueClient;
import com.its.userservice.dto.IssueResponse;
import com.its.userservice.dto.LoginRequest;
import com.its.userservice.dto.UserRequest;
import com.its.userservice.dto.UserResponse;
import com.its.userservice.entity.User;
import com.its.userservice.exception.DuplicateResourceException;
import com.its.userservice.exception.InvalidCredentialsException;
import com.its.userservice.exception.ResourceNotFoundException;
import com.its.userservice.repository.UserRepository;
import com.its.userservice.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final IssueClient issueClient;


    public UserServiceImpl(UserRepository userRepository,IssueClient issueClient) {
        this.userRepository = userRepository;
        this.issueClient=issueClient;
    }


    @Override
    public UserResponse createUser(UserRequest request) {

        // Check whether email already exists
        if (userRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException(
                    "A user with email "
                            + request.getEmail()
                            + " already exists"
            );
        }


        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setProfile(request.getProfile());
        user.setRole(request.getRole());


        User savedUser = userRepository.save(user);

        return convertToResponse(savedUser);
    }


    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId
                        )
                );

        return convertToResponse(user);
    }


    @Override
    @Transactional(readOnly = true)
    public UserResponse login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid email or password"
                        )
                );


        if (!user.getPassword().equals(request.getPassword())) {

            throw new InvalidCredentialsException(
                    "Invalid email or password"
            );
        }


        return convertToResponse(user);
    }


    private UserResponse convertToResponse(User user) {

        return new UserResponse(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getProfile(),
                user.getRole()
        );
    }


	@Override
	@Transactional(readOnly=true)
	public List<IssueResponse> getIssuesByUser(Long assigneeId) {
		
		userRepository.findById(assigneeId).orElseThrow(()->
			new ResourceNotFoundException("user not found with user id:"+assigneeId)
		);
		return issueClient.getIssuesByAssignee(assigneeId);
	}


	@Override
	public List<IssueResponse> getIssuesByUsername(String username) {
		User user=userRepository.findByName(username).orElseThrow(()->
			new ResourceNotFoundException("user not found with name:"+username)
		);
		return issueClient.getIssuesByAssignee(user.getUserId());
	}
}