package com.example.CourseSearch.Security;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Users1repo extends JpaRepository<Users1,Integer> {
     Users1 findByname(String username);
}
