package com.example.CourseSearch.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Eligibity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long E_id;
    private String E_name;

}
