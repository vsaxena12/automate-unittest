package com.automate.unittest.dao;

import com.automate.unittest.model.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientDAOInterface extends JpaRepository<PatientEntity, UUID> {
    //Jpa Already has the following CRUD functionality
    //void save(PatientEntity patientEntity);
    boolean existsByEmail(String email);
}
