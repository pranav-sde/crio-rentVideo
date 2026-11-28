package com.video.videorental.service;

import com.video.videorental.dto.LoginRequest;
import com.video.videorental.dto.LoginResponse;
import com.video.videorental.dto.RegisterRequest;
import com.video.videorental.dto.RegisterResponse;
import com.video.videorental.entity.UserEntity;
import com.video.videorental.enums.Role;
import com.video.videorental.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.Optional;
import java.util.function.Supplier;

@Service
@RequiredArgsConstructor
public class UserService {
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;

    @Autowired
    private final JwtService jwtService;

    @Transactional
    public RegisterResponse registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already registered: " + request.getEmail());
        }

        // assigning default role as CUSTOMER
        Role assignedRole = (request.getRole() != null) ? request.getRole() : Role.CUSTOMER;

        UserEntity userEntity = UserEntity.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .role(assignedRole)
                .build();

        UserEntity savedUser = userRepository.save(userEntity);

        return RegisterResponse.builder()
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .role(savedUser.getRole())
                .build();
    }


    public LoginResponse loginUser(LoginRequest request) throws IllegalArgumentException{
        if(ObjectUtils.isEmpty(request))
            throw new IllegalArgumentException("Request is null");

        Optional<UserEntity> userEntity = userRepository.findByEmail(request.getEmail());

        UserEntity user = userEntity.orElseThrow();
        return LoginResponse.builder()
                .email(user.getEmail())
                .token(jwtService.generateToken(user))
                .build();
    }
}