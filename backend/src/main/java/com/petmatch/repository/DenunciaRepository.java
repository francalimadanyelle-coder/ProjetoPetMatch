package com.petmatch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petmatch.model.Denuncia;
import java.util.List;

public interface DenunciaRepository extends JpaRepository<Denuncia, Long> {
    List<Denuncia> findByUserId(Long userId);
}
