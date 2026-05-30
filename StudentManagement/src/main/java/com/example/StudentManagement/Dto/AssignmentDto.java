package com.example.StudentManagement.Dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentDto {

    private int id;
    private String title;
    private String subject;
    private String description;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
    private String teacherName;
}
