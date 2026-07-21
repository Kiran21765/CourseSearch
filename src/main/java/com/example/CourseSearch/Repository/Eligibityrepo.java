package com.example.CourseSearch.Repository;

import com.example.CourseSearch.Entity.Eligibity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Eligibityrepo extends JpaRepository<Eligibity,Long> {
}
