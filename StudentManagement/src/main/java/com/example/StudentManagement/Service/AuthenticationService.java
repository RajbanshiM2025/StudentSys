package com.example.StudentManagement.Service;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.StudentManagement.API.ApiResponse;
import com.example.StudentManagement.Dto.AuthenticationRequest;
import com.example.StudentManagement.Dto.RegisterUserDto;
import com.example.StudentManagement.Enum.RoleEnum;
import com.example.StudentManagement.Model.Role;
import com.example.StudentManagement.Model.UsersModel;
import com.example.StudentManagement.StuRepo.RoleRepository;
import com.example.StudentManagement.StuRepo.StuRepo;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final StuRepo userRepository;
    private final JwtService jwtService;
    private final RoleRepository roleRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    public ApiResponse register(@Valid RegisterUserDto dto) {

        RoleEnum roleEnum;
        try {
            roleEnum = RoleEnum.valueOf(dto.getRole());
        } catch (Exception e) {
            throw new RuntimeException("Invalid role: " + dto.getRole());
        }

        Role role = roleRepository.findByRole(roleEnum);
        if (role == null) {
            throw new RuntimeException("Role not found in database: " + dto.getRole());
        }

        if (userRepository.findByEmail(dto.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        String phone = "+977" + dto.getContactNumber();

        UsersModel user = UsersModel.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(phone)       
                .roleName(dto.getRole())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(role)
                .build();

        userRepository.save(user);

        var jwtToken = jwtService.generateToken(user);
        var refreshToken = jwtService.generateRefresh(new HashMap<>(), user);

        return ApiResponse.builder()
                .statusCode(HttpStatus.OK.value())
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .role(user.getRoleName())
                .userId(user.getId())
                .build();
    }

    public ApiResponse authenticate(AuthenticationRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword())
        );

        var user = userRepository.findByEmail(request.getEmail());
        if (user == null) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        var jwtToken = jwtService.generateToken(user);
        var refreshToken = jwtService.generateRefresh(new HashMap<>(), user);

        return ApiResponse.builder()
                .statusCode(HttpStatus.OK.value())
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .role(user.getRoleName())
                .userId(user.getId())
                .build();
    }
}

