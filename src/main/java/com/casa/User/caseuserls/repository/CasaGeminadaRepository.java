package com.casa.User.caseuserls.repository;

import com.casa.User.caseuserls.model.CasaGeminadaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CasaGeminadaRepository extends JpaRepository<CasaGeminadaModel, Long> {
    boolean existsByEmail(String email);
}

