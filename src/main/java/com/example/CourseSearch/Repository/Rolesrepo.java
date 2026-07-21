package com.example.CourseSearch.Repository;

import com.example.CourseSearch.Entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Rolesrepo extends JpaRepository<Roles,Long> {
}
