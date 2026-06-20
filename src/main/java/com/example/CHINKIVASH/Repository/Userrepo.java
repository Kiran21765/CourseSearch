package com.example.CHINKIVASH.Repository;

import com.example.CHINKIVASH.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Userrepo extends JpaRepository<Users,Long> {
}
