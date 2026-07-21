package com.example.CourseSearch.Repository;

import com.example.CourseSearch.Entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Organizatonrepo extends JpaRepository<Organization,Long> {
}
