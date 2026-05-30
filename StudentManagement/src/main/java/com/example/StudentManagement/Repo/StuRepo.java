package com.example.StudentManagement.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentManagement.StuModel.UsersModel;

@Repository
public interface StuRepo extends JpaRepository<UsersModel, Integer> {

}
