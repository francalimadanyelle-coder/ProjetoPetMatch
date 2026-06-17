package com.petmatch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petmatch.model.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long> {}
