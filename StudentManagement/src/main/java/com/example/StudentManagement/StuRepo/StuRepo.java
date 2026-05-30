package com.example.StudentManagement.StuRepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentManagement.Model.UsersModel;


@Repository
public interface StuRepo extends JpaRepository<UsersModel, Integer> {
UsersModel findByEmail(String email);
}
