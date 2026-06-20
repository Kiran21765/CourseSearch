package com.example.CHINKIVASH.Repository;

import com.example.CHINKIVASH.Entity.Domain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Domainrepo extends JpaRepository<Domain,Long> {
}
