package com.example.CourseSearch.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Reviews {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long r_id;
    private Integer r_rating;
    private String r_comment;
    @ManyToOne
    @JoinColumn(name = "User_id")
    private Users users;
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

}
