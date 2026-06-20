package com.example.CHINKIVASH.Repository;

import com.example.CHINKIVASH.Entity.Eligibity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Eligibityrepo extends JpaRepository<Eligibity,Long> {
}
