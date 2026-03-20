package com.example.bookmyshowlld.repositories;

import com.example.bookmyshowlld.models.Audi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AudiRepository extends JpaRepository<Audi, Long> {
}
