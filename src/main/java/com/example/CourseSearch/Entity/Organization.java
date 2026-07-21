package com.example.CourseSearch.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Organization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long o_id;
    private String o_name;
    private String o_city;
    private String o_address;
    private String o_contact;
    private String o_website;

}
