package com.example.studentManagement.controller;

import com.example.studentManagement.Dto.StudentDTO;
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
    public List<StudentDTO> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public StudentDTO save(@PathVariable Integer id){
        return service.findById(id);
    }

    @PostMapping("/save")
    public StudentDTO save(@RequestBody StudentDTO dto){
        return service.save(dto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Integer id){
        service.deleteById(id);
    }

    @PutMapping("/update")
    public StudentDTO update(@RequestBody StudentDTO dto){
        return service.update(dto);
    }
}
