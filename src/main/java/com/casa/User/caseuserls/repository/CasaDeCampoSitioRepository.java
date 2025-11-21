package com.casa.User.caseuserls.repository;

import com.casa.User.caseuserls.model.CasaDeCampoSitioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CasaDeCampoSitioRepository extends JpaRepository<CasaDeCampoSitioModel, Long> {
    boolean existsByEmail(String email);
}
