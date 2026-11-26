
package com.jobportal.user.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.common.response.ApiResponse;
import com.jobportal.user.dto.AdminUserResponse;
import com.jobportal.user.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

	private final UserService userService;

	// View all users with pagination
	@GetMapping("/users")
	public ResponseEntity<ApiResponse<Page<AdminUserResponse>>> getAllUsers(
			@RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "5") int size) {

		Pageable pageable = PageRequest.of(page, size);

		Page<AdminUserResponse> users = userService.getAllUsers(pageable);

		return ResponseEntity.ok(new ApiResponse<>(true, "Users retrieved successfully", users));
	}

	// Delete user
	@DeleteMapping("/users/{userId}")
	public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable("userId") Long userId) {

		userService.deleteUser(userId);

		return ResponseEntity.ok(new ApiResponse<>(true, "User deleted successfully", null));
	}
}
