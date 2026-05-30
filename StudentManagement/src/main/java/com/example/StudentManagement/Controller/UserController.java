package com.example.StudentManagement.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentManagement.Service.StuService;

import lombok.RequiredArgsConstructor;

import com.example.StudentManagement.Model.UsersModel;

@RestController
@RequestMapping("/students")
@Validated
@RequiredArgsConstructor
public class UserController {

     private final StuService uservice = null;

     @PostMapping("/enter")
    public ResponseEntity<String> save(@RequestBody UsersModel entity) {
        uservice.insert(entity);
        return ResponseEntity.ok("Success");
    }

    @GetMapping("/all")
    public ResponseEntity<List<UsersModel>> display() {
        List<UsersModel> list = uservice.getAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UsersModel> getUser(@PathVariable("id") int id) {
        UsersModel model = uservice.getById(id);
        return ResponseEntity.ok(model);
    }

    @DeleteMapping("/deleteuser/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable("id") int id) {
        uservice.delete(id);
        return ResponseEntity.ok("Success");
    }

    @PatchMapping("/update")
    public ResponseEntity<String> updateUser(@RequestBody UsersModel entity) {
        uservice.update(entity);
        return ResponseEntity.ok("Success");
    }
}