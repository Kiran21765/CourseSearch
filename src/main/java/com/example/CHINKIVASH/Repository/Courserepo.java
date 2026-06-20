package com.example.CHINKIVASH.Repository;

import com.example.CHINKIVASH.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Courserepo extends JpaRepository<Course,Long> {
}
