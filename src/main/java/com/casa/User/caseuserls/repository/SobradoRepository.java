package com.casa.User.caseuserls.repository;

import com.casa.User.caseuserls.model.SobradoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SobradoRepository extends JpaRepository<SobradoModel, Long> {
    boolean existsByEmail(String email);
}
