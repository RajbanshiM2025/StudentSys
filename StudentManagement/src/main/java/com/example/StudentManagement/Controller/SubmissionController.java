package com.example.StudentManagement.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.StudentManagement.Dto.AssignmentSubmissionDto;
import com.example.StudentManagement.Service.AssignmentSubmissionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final AssignmentSubmissionService submissionService;

    // Student submits
    @PostMapping("/submit/{assignmentId}/{email}")
    public ResponseEntity<AssignmentSubmissionDto> submit(
            @PathVariable int assignmentId,
            @PathVariable String email) {

        return ResponseEntity.ok(
                submissionService.submit(assignmentId, email)
        );
    }

    // Teacher sees who submitted
    @GetMapping("/assignment/{id}")
    public List<AssignmentSubmissionDto> getByAssignment(@PathVariable int id) {
        return submissionService.getAssignmentSubmissions(id);
    }
}
