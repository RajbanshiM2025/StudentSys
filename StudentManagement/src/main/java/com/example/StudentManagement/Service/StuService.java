package com.example.StudentManagement.Service;

import java.util.List;

import com.example.StudentManagement.Model.UsersModel;

public interface StuService {
    public void insert(UsersModel model);
    public List<UsersModel> getAll();
    public UsersModel getById(int id);
    public void delete(int id);
    public void update(UsersModel model);

    

}
