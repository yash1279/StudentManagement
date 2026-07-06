package com.example.studentManagement.repositary;

import com.example.studentManagement.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepositary extends JpaRepository<StudentEntity,Integer> {
}
