package com.casa.User.caseuserls.repository;

import com.casa.User.caseuserls.model.CasaConteinerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CasaConteinerRepository extends JpaRepository<CasaConteinerModel, Long> {
    boolean existsByEmail(String email);

}

