package com.example.StudentManagement.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.StudentManagement.Dto.AttendanceDto;
import com.example.StudentManagement.Model.AttendanceModel;
import com.example.StudentManagement.Model.UsersModel;
import com.example.StudentManagement.StuRepo.AttendanceRepo;
import com.example.StudentManagement.StuRepo.StuRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepo attendanceRepo;
    private final StuRepo userRepo;

    public AttendanceDto markAttendance(String teacherEmail, String studentEmail, boolean present) {

        UsersModel teacher = userRepo.findByEmail(teacherEmail);
        UsersModel student = userRepo.findByEmail(studentEmail);

        AttendanceModel attendance = AttendanceModel.builder()
                .date(LocalDate.now())
                .present(present)
                .student(student)
                .teacher(teacher)
                .build();

        attendanceRepo.save(attendance);

        return AttendanceDto.builder()
                .id(attendance.getId())
                .date(attendance.getDate())
                .present(attendance.isPresent())
                .studentName(student.getName())
                .teacherName(teacher.getName())
                .build();
    }

   

    // GET ALL ATTENDANCE OF A STUDENT
    public List<AttendanceDto> getStudentAttendance(String studentEmail) {

        UsersModel student = userRepo.findByEmail(studentEmail);

        return attendanceRepo.findByStudent(student)
                .stream()
                .map(a -> AttendanceDto.builder()
                        .id(a.getId())
                        .date(a.getDate())
                        .present(a.isPresent())
                        .studentName(student.getName())
                        .teacherName(a.getTeacher().getName())
                        .build())
                .collect(Collectors.toList());
    }
}

