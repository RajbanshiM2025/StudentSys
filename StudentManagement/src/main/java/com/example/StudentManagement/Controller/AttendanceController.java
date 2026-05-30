package com.example.StudentManagement.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentManagement.Dto.AttendanceDto;
import com.example.StudentManagement.Service.AttendanceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/mark")
    public AttendanceDto mark(
            @RequestParam String teacherEmail,
            @RequestParam String studentEmail,
            @RequestParam boolean present
    ) {
        return attendanceService.markAttendance(teacherEmail, studentEmail, present);
    }

  

    @GetMapping("/student")
    public List<AttendanceDto> studentAttendance(@RequestParam String studentEmail) {
        return attendanceService.getStudentAttendance(studentEmail);
    }
}
