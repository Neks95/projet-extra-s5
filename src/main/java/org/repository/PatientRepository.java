package org.repository;

import org.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
    List<Patient> findByNomContainingIgnoreCase(String nom);
    List<Patient> findByGroupeSanguinIdGroupeSanguin(Integer idGroupeSanguin);
}