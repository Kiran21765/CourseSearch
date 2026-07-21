package com.example.CourseSearch.Repository;

import com.example.CourseSearch.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Userrepo extends JpaRepository<Users,Long> {
}
