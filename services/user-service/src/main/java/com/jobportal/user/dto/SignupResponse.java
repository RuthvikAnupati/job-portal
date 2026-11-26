
package com.jobportal.user.dto;

import com.jobportal.user.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SignupResponse {

    private Long id;

    private String fullName;

    private String email;

    private Role role;

    private String message;
}
