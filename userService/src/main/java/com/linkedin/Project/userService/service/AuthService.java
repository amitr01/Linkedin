package com.linkedin.Project.userService.service;

import com.linkedin.Project.userService.dto.LoginRequestDto;
import com.linkedin.Project.userService.dto.SignupRequestDto;
import com.linkedin.Project.userService.dto.UserDto;
import com.linkedin.Project.userService.entity.User;
import com.linkedin.Project.userService.exception.BadRequestException;
import com.linkedin.Project.userService.exception.ResourceNotFoundException;
import com.linkedin.Project.userService.repository.UserRepository;
import com.linkedin.Project.userService.util.Bcrypt;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final JwtService jwtService;

    public UserDto signUp(SignupRequestDto signupRequestDto) {
        log.info("Signup a user with email: {}",signupRequestDto.getEmail());
        boolean exists = userRepository.existsByEmail(signupRequestDto.getEmail());
        if(exists) {
            throw new BadRequestException("User already exists");
        }

        User user = modelMapper.map(signupRequestDto, User.class);
        user.setPassword(Bcrypt.hash(signupRequestDto.getPassword()));

        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    public String login(LoginRequestDto loginRequestDto) {
        log.info("Login request for user with email : {}",loginRequestDto.getEmail());

        User user = userRepository.findByEmail(loginRequestDto.getEmail()).orElseThrow(()->new BadRequestException("Incorrect email or password"));
        boolean isPasswordMatch = Bcrypt.match(loginRequestDto.getPassword(),user.getPassword());
        if(!isPasswordMatch) {
            throw new BadRequestException("Incorrect email or password");
        }
        return jwtService.generateAccessToken(user);
    }
}
