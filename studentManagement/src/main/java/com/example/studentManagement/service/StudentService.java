package com.example.studentManagement.service;

import com.example.studentManagement.Dto.StudentDTO;
import com.example.studentManagement.entity.StudentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.studentManagement.repositary.StudentRepositary;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    @Autowired
   StudentRepositary repo;

    public List<StudentDTO> findAll(){
        List<StudentDTO> list = new ArrayList<>();
        List<StudentEntity> listEntity = repo.findAll();
        for (StudentEntity studentEntity : listEntity) {
            StudentDTO dto = new StudentDTO();
            dto.setId(studentEntity.getId());
            dto.setName(studentEntity.getName());
            dto.setEmail(studentEntity.getEmail());
            list.add(dto);
        }
       return list;
    }

    public StudentDTO findById(Integer id){

        StudentEntity entity = repo.findById(id).orElse(null);
        StudentDTO dto = new StudentDTO();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());

        return dto;

    }

   public StudentDTO update(StudentDTO dto) {

       StudentEntity entity = new StudentEntity();

       entity.setId(dto.getId());
       entity.setName(dto.getName());
       entity.setEmail(dto.getEmail());

       repo.save(entity);
       return dto;
   }

    public StudentDTO save(StudentDTO dto){
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setId(dto.getId());
        studentEntity.setName(dto.getName());
        studentEntity.setEmail(dto.getEmail());

        repo.save(studentEntity);
        return dto;
    }

    public void deleteById(Integer id){
        repo.deleteById(id);
    }
}
