package com.example.StudentManagement.Controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.StudentManagement.Dto.AssignmentDto;
import com.example.StudentManagement.Service.AssignmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    // Teacher creates assignment
    @PostMapping("/create/{teacherEmail}")
    public ResponseEntity<AssignmentDto> createAssignment( @PathVariable String teacherEmail,
            @RequestBody AssignmentDto dto) {

        AssignmentDto result = assignmentService.createAssignment(dto, teacherEmail);
        return ResponseEntity.ok(result);
    }

    // Get all assignments
    @GetMapping
    public List<AssignmentDto> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    // Get assignments by teacher
    @GetMapping("/teacher/{email}")
    public List<AssignmentDto> getTeacherAssignments(@PathVariable String email) {
        return assignmentService.getTeacherAssignments(email);
    }

    // Get a specific assignment
    @GetMapping("/{id}")
    public AssignmentDto getAssignment(@PathVariable int id) {
        return assignmentService.getAssignment(id);
    }
}

