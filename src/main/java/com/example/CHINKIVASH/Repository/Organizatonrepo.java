package com.example.CHINKIVASH.Repository;

import com.example.CHINKIVASH.Entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Organizatonrepo extends JpaRepository<Organization,Long> {
}
