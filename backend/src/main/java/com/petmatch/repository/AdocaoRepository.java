package com.petmatch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petmatch.model.Adocao;

public interface AdocaoRepository extends JpaRepository<Adocao, Long> {}
