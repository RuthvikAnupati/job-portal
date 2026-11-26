
package com.jobportal.user.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jobportal.user.dto.AdminUserResponse;
import com.jobportal.user.dto.LoginRequest;
import com.jobportal.user.dto.LoginResponse;
import com.jobportal.user.dto.ProfileUpdateRequest;
import com.jobportal.user.dto.SignupRequest;
import com.jobportal.user.dto.SignupResponse;
import com.jobportal.user.dto.UserProfileResponse;

public interface UserService {

    SignupResponse registerUser(SignupRequest request);

    LoginResponse loginUser(LoginRequest request);

    UserProfileResponse getMyProfile(Long userId);

    UserProfileResponse updateMyProfile(
            Long userId,
            ProfileUpdateRequest request
    );
    
    Page<AdminUserResponse> getAllUsers(Pageable pageable);
    
    void deleteUser(Long userId);
}
