package com.example.StudentManagement.StuRepo;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagement.Model.AssignmentModel;
import com.example.StudentManagement.Model.UsersModel;



public interface AssignmentRepo extends JpaRepository<AssignmentModel, Integer> {
    List<AssignmentModel> findByTeacher(UsersModel teacher);
}






