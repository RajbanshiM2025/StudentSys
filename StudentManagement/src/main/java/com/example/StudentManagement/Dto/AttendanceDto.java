package com.example.StudentManagement.Dto;

import java.time.LocalDate;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceDto {

    private int id;
    private LocalDate date;
    private boolean present;
    private String studentName;
    private String teacherName;
}
