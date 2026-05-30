package com.example.StudentManagement.Model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentSubmissionModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDateTime submittedAt;
    private boolean submittedWithinDeadline;

    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private AssignmentModel assignment;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private UsersModel student;
}

