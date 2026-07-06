package com.example.studentManagement.service;

import com.example.studentManagement.entity.StudentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.studentManagement.repositary.StudentRepositary;

import java.util.List;

@Service
public class StudentService {

    @Autowired
   StudentRepositary repo;

    public List<StudentEntity> findAll(){
        return repo.findAll();
    }

    public StudentEntity findById(Integer id){
        return repo.findById(id).orElse(null);
    }

    public StudentEntity update(StudentEntity entity){
        return repo.save(entity);
    }

    public StudentEntity save(StudentEntity entity){
        return repo.save(entity);
    }

    public void deleteById(Integer id){
        repo.deleteById(id);
    }
}
