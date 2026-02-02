package com.linkedin.Project.userService.dto;

import lombok.Data;

@Data
public class LoginRequestDto {
    String email;

    String password;
}
