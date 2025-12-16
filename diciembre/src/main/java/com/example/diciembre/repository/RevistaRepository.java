package com.example.diciembre.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.diciembre.entity.Revista;

@Repository
public interface RevistaRepository extends JpaRepository<Revista, Long> {
}