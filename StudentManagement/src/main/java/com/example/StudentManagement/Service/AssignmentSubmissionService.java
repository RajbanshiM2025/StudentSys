package com.example.StudentManagement.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.StudentManagement.Dto.AssignmentSubmissionDto;
import com.example.StudentManagement.Model.AssignmentModel;
import com.example.StudentManagement.Model.AssignmentSubmissionModel;
import com.example.StudentManagement.Model.UsersModel;
import com.example.StudentManagement.StuRepo.AssignmentRepo;
import com.example.StudentManagement.StuRepo.AssignmentSubmissionRepo;
import com.example.StudentManagement.StuRepo.StuRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssignmentSubmissionService {

    private final AssignmentSubmissionRepo submissionRepo;
    private final AssignmentRepo assignmentRepo;
    private final StuRepo userRepo;

    // STUDENT SUBMITS ASSIGNMENT
    public AssignmentSubmissionDto submit(int assignmentId, String studentEmail) {

        AssignmentModel assignment = assignmentRepo.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        UsersModel student = userRepo.findByEmail(studentEmail);

        if (student == null)
            throw new RuntimeException("Student not found");

        LocalDateTime now = LocalDateTime.now();

        boolean isOnTime = now.toLocalDate().isBefore(assignment.getDueDate())
                || now.toLocalDate().isEqual(assignment.getDueDate());

        AssignmentSubmissionModel s = AssignmentSubmissionModel.builder()
                .assignment(assignment)
                .student(student)
                .submittedAt(now)
                .submittedWithinDeadline(isOnTime)
                .build();

        submissionRepo.save(s);

        return toDto(s);
    }

    // GET all submissions of an assignment (Teacher)
    public List<AssignmentSubmissionDto> getAssignmentSubmissions(int assignmentId) {
        AssignmentModel assignment = assignmentRepo.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        return submissionRepo.findByAssignment(assignment)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private AssignmentSubmissionDto toDto(AssignmentSubmissionModel s) {
        return AssignmentSubmissionDto.builder()
                .id(s.getId())
                .assignmentId(s.getAssignment().getId())
                .studentName(s.getStudent().getName())
                .submittedAt(s.getSubmittedAt())
                .submittedWithinDeadline(s.isSubmittedWithinDeadline())
                .build();
    }
}
