package com.example.CHINKIVASH.Repository;

import com.example.CHINKIVASH.Entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Rolesrepo extends JpaRepository<Roles,Long> {
}
