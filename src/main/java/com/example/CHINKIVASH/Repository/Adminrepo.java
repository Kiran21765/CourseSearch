package com.example.CHINKIVASH.Repository;

import com.example.CHINKIVASH.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Adminrepo extends JpaRepository<Admin,Long> {
}
