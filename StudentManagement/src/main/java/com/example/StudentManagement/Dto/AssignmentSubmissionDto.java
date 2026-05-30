package com.example.StudentManagement.Dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AssignmentSubmissionDto {
    private int id;
    private int assignmentId;
    private String studentName;
    private LocalDateTime submittedAt;
    private boolean submittedWithinDeadline;
}
