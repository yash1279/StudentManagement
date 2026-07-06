package com.example.studentManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class StudentEntity {

    @Id
    private int id;
    private String Name;
    private String Email;
}
