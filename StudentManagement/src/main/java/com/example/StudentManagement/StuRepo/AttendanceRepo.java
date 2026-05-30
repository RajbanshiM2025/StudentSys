package com.example.StudentManagement.StuRepo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentManagement.Model.AttendanceModel;
import com.example.StudentManagement.Model.UsersModel;

@Repository
public interface AttendanceRepo extends JpaRepository<AttendanceModel, Integer> {
    List<AttendanceModel> findByDate(LocalDate date);
    List<AttendanceModel> findByStudent(UsersModel student);
}

