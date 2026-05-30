package com.example.StudentManagement.StuRepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagement.Model.AssignmentModel;
import com.example.StudentManagement.Model.AssignmentSubmissionModel;
import com.example.StudentManagement.Model.UsersModel;

public interface AssignmentSubmissionRepo extends JpaRepository<AssignmentSubmissionModel, Integer> {
    List<AssignmentSubmissionModel> findByAssignment(AssignmentModel assignment);
    List<AssignmentSubmissionModel> findByStudent(UsersModel student);
}
