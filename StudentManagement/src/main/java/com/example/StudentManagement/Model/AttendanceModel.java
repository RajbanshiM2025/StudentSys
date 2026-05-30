package com.example.StudentManagement.Model;

import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDate date;

    private boolean present; 

    @ManyToOne
    @JoinColumn(name = "student_id")
    private UsersModel student;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private UsersModel teacher;
}
