package com.example.CourseSearch.Security;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Users1 {
    @Id
    private int id;
    private  String name;
    private String password;
}
