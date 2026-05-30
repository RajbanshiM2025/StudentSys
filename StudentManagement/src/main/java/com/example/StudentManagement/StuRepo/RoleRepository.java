package com.example.StudentManagement.StuRepo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentManagement.Enum.RoleEnum;
import com.example.StudentManagement.Model.Role;

@Repository
public interface RoleRepository extends CrudRepository<Role, Integer> {
        Role findByRole(RoleEnum role);
}
