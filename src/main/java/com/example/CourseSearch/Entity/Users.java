package com.example.CourseSearch.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long User_id;
    private String User_name;
    private String User_email;
    private String User_password;
    private String User_phone_num;
    @ManyToOne
    @JoinColumn(name = "r_id")
    private Roles  roles;
}
