package com.example.studentManagement.controller;

import com.example.studentManagement.entity.StudentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.studentManagement.service.StudentService;

import java.util.List;

@RestController
public class StudentContoller {

    @Autowired
    StudentService service;

    @GetMapping("/all")
    public List<StudentEntity> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public StudentEntity save(@PathVariable Integer id){
        return service.findById(id);
    }

    @PostMapping("/save")
    public StudentEntity save(@RequestBody StudentEntity studentEntity){
        return service.save(studentEntity);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Integer id){
        service.deleteById(id);
    }

    @PutMapping("/update")
    public StudentEntity update(@RequestBody StudentEntity studentEntity){
        return service.update(studentEntity);
    }
}
