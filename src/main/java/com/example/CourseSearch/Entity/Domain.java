package com.example.CourseSearch.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Domain {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long d_id;
    private String d_name;
    @ManyToOne
    @JoinColumn(name = "Eligibity_id")
    private  Eligibity eligibity;
}
