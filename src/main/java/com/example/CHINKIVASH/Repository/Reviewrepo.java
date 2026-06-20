package com.example.CHINKIVASH.Repository;

import com.example.CHINKIVASH.Entity.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Reviewrepo extends JpaRepository<Reviews,Long> {
}
