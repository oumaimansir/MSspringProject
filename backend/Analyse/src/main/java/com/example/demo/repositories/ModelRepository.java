package com.example.demo.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Modele;

public interface ModelRepository extends JpaRepository<Modele, Long> {

}
