package com.example.CourseSearch.Repository;

import com.example.CourseSearch.Entity.Domain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Domainrepo extends JpaRepository<Domain,Long> {
}
