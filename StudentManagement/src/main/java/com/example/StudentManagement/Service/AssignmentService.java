package com.example.StudentManagement.Service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.StudentManagement.Dto.AssignmentDto;
import com.example.StudentManagement.Model.AssignmentModel;
import com.example.StudentManagement.Model.UsersModel;
import com.example.StudentManagement.StuRepo.AssignmentRepo;
import com.example.StudentManagement.StuRepo.StuRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepo assignmentRepository;
    private final StuRepo userRepository;

    // CREATE ASSIGNMENT — TEACHER ONLY
    public AssignmentDto createAssignment(AssignmentDto dto, String teacherEmail) {

        UsersModel teacher = userRepository.findByEmail(teacherEmail);

        if (teacher == null) {
            throw new RuntimeException("Teacher not found");
        }

        AssignmentModel assignment = AssignmentModel.builder()
                .title(dto.getTitle())
                .subject(dto.getSubject())
                .description(dto.getDescription())
                .dueDate(dto.getDueDate())
                .createdAt(LocalDateTime.now())
                .teacher(teacher)
                .build();

        assignmentRepository.save(assignment);

        return AssignmentDto.builder()
                .id(assignment.getId())
                .title(assignment.getTitle())
                .subject(assignment.getSubject())
                .description(assignment.getDescription())
                .dueDate(assignment.getDueDate())
                .createdAt(assignment.getCreatedAt())
                .teacherName(teacher.getName())
                .build();
    }

    // GET ALL ASSIGNMENTS (Student + Teacher)
    public List<AssignmentDto> getAllAssignments() {
        return assignmentRepository.findAll()
                .stream()
                .map(a -> AssignmentDto.builder()
                        .id(a.getId())
                        .title(a.getTitle())
                        .subject(a.getSubject())
                        .description(a.getDescription())
                        .dueDate(a.getDueDate())
                        .createdAt(a.getCreatedAt())
                        .teacherName(a.getTeacher().getName())
                        .build())
                .collect(Collectors.toList());
    }

    // GET ASSIGNMENTS CREATED BY A PARTICULAR TEACHER
    public List<AssignmentDto> getTeacherAssignments(String teacherEmail) {

        UsersModel teacher = userRepository.findByEmail(teacherEmail);

        List<AssignmentModel> list = assignmentRepository.findByTeacher(teacher);

        return list.stream()
                .map(a -> AssignmentDto.builder()
                        .id(a.getId())
                        .title(a.getTitle())
                        .subject(a.getSubject())
                        .description(a.getDescription())
                        .dueDate(a.getDueDate())
                        .createdAt(a.getCreatedAt())
                        .teacherName(teacher.getName())
                        .build())
                .collect(Collectors.toList());
    }

    // GET SINGLE ASSIGNMENT
    public AssignmentDto getAssignment(int id) {

        AssignmentModel a = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        return AssignmentDto.builder()
                .id(a.getId())
                .title(a.getTitle())
                .subject(a.getSubject())
                .description(a.getDescription())
                .dueDate(a.getDueDate())
                .createdAt(a.getCreatedAt())
                .teacherName(a.getTeacher().getName())
                .build();
    }
}



