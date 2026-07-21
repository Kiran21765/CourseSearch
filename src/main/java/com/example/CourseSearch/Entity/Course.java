package com.example.CourseSearch.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long c_id;
    private String c_name;
    private String c_duration;
    private String c_type;
    private String c_description;
    @ManyToOne
    @JoinColumn(name = "domain_id")
    private Domain domain;
    @ManyToOne
    @JoinColumn(name ="Eligibity_id")
    private Eligibity eligibity;
    @ManyToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

}
