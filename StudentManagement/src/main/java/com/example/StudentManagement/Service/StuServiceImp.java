package com.example.StudentManagement.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.StudentManagement.Model.UsersModel;
import com.example.StudentManagement.StuRepo.StuRepo;


@Service
public class StuServiceImp implements StuService {

    
    private final StuRepo r;
    public StuServiceImp( StuRepo r){
        this.r = r;
    } 

    @Override
     public void insert(UsersModel model){
        r.save(model);
     }

    @Override
    public List<UsersModel> getAll(){
       List<UsersModel> list = r.findAll();
       return list.isEmpty()?new ArrayList<>():list;
    }

    @Override
    public UsersModel getById(int id){
        Optional<UsersModel>one=r.findById(id);
        return one.orElse(null);
    }

    @Override
    public void delete(int id){
       r.deleteById(id);
    }

    @Override
    public void update(UsersModel model){
        Optional<UsersModel>one=r.findById(model.getId());
        if(one.isPresent()){
            UsersModel m=one.get();
            m.setName(model.getName());
            m.setEmail(model.getEmail());
            r.save(m);
        }
    }

    
}
