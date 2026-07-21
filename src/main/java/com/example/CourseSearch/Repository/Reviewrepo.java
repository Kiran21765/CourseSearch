package com.example.CourseSearch.Repository;

import com.example.CourseSearch.Entity.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Reviewrepo extends JpaRepository<Reviews,Long> {
}
