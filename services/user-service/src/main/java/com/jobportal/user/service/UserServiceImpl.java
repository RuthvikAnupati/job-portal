
package com.jobportal.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobportal.common.exception.BadRequestException;
import com.jobportal.common.exception.DuplicateResourceException;
import com.jobportal.common.exception.ResourceNotFoundException;

import com.jobportal.user.Role;
import com.jobportal.user.dto.SignupRequest;
import com.jobportal.user.dto.SignupResponse;
import com.jobportal.user.dto.LoginRequest;
import com.jobportal.user.dto.LoginResponse;
import com.jobportal.user.dto.ProfileUpdateRequest;
import com.jobportal.user.dto.UserProfileResponse;

import com.jobportal.user.entity.User;
import com.jobportal.user.repository.UserRepository;
import com.jobportal.user.security.JwtService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jobportal.user.dto.AdminUserResponse;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	@Override
	public SignupResponse registerUser(SignupRequest request) {

		// Step 1: Check duplicate email
		String email = request.getEmail().trim().toLowerCase();

		if (userRepository.existsByEmail(email)) {
			throw new DuplicateResourceException("Email already registered");
		}

		// Step 2: Prevent public ADMIN registration
		if (request.getRole() == Role.ADMIN) {
			throw new BadRequestException("Admin registration is not allowed");
		}

		// Step 3: Create User object
		User user = new User();

		user.setFullName(request.getFullName().trim());
		user.setEmail(email);

		// Step 4: Encode password using BCrypt
		user.setPassword(passwordEncoder.encode(request.getPassword()));

		user.setPhone(request.getPhone());
		user.setRole(request.getRole());

		// Step 5: Save user in PostgreSQL
		User savedUser = userRepository.save(user);

		// Step 6: Return response
		return new SignupResponse(savedUser.getId(), savedUser.getFullName(), savedUser.getEmail(), savedUser.getRole(),
				"User registered successfully");
	}

	@Override
	public LoginResponse loginUser(LoginRequest request) {

		// Step 1: Normalize email
		String email = request.getEmail().trim().toLowerCase();

		// Step 2: Find user by email
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new BadRequestException("Invalid email or password"));

		// Step 3: Verify password
		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {

			throw new BadRequestException("Invalid email or password");
		}

		// Step 4: Generate JWT token
		String token = jwtService.generateToken(user);

		// Step 5: Return login response
		return new LoginResponse(user.getId(), user.getFullName(), user.getEmail(), user.getRole(), token,
				"Login successful");
	}

	@Override
	public UserProfileResponse getMyProfile(Long userId) {

		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		return new UserProfileResponse(user.getId(), user.getFullName(), user.getEmail(), user.getPhone(),
				user.getRole(), user.getProfileImageUrl(), user.getCreatedAt(), user.getUpdatedAt());
	}

	@Override
	public UserProfileResponse updateMyProfile(Long userId, ProfileUpdateRequest request) {

		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		user.setFullName(request.getFullName().trim());
		user.setPhone(request.getPhone());
		user.setProfileImageUrl(request.getProfileImageUrl());

		User updatedUser = userRepository.save(user);

		return new UserProfileResponse(updatedUser.getId(), updatedUser.getFullName(), updatedUser.getEmail(),
				updatedUser.getPhone(), updatedUser.getRole(), updatedUser.getProfileImageUrl(),
				updatedUser.getCreatedAt(), updatedUser.getUpdatedAt());
	}

	@Override
	public Page<AdminUserResponse> getAllUsers(Pageable pageable) {

		return userRepository.findAll(pageable).map(user -> new AdminUserResponse(user.getId(), user.getFullName(),
				user.getEmail(), user.getPhone(), user.getRole(), user.getProfileImageUrl(), user.getCreatedAt()));
	}

	@Override
	public void deleteUser(Long userId) {

		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		userRepository.delete(user);
	}

}
