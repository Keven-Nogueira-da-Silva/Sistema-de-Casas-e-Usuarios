package com.casa.User.caseuserls.repository;

import com.casa.User.caseuserls.model.CasaTerreaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CasaTerreaRepository extends JpaRepository<CasaTerreaModel, Long> {
    boolean existsByEmail(String email);
}
