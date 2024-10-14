package com.example.four_wheels.repository;

import com.example.four_wheels.model.Automaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AutomakerRepository extends JpaRepository<Automaker, Long> {
    @Query("SELECT a FROM Automaker a WHERE a.name = ?1")
    Optional<Automaker> findByName(String name);
}