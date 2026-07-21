package com.example.CourseSearch.Repository;

import com.example.CourseSearch.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Adminrepo extends JpaRepository<Admin,Long> {
}
