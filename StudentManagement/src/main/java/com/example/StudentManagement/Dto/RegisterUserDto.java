package com.example.StudentManagement.Dto;
import org.springframework.stereotype.Component;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Component
public class RegisterUserDto {
    private String name;
    private String email;
    private String contactNumber;
    private String role;
    private String password;

}
