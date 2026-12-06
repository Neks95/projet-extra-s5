package org.service;


import org.model.Patient;
import org.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository repository;
    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

   public List<Patient> findAll() {
        return repository.findAll();
    }

    public Patient findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable : " + id));
    }

    public List<Patient> searchByNom(String nom) {
        return repository.findByNomContainingIgnoreCase(nom);
    }

    public Patient save(Patient patient) {
        return repository.save(patient);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    public Patient updateQrcode(Integer id, String qrcodeUrl) {
        Patient patient = findById(id);
        patient.setHasQrcode(true);
        patient.setQrcodeUrl(qrcodeUrl);
        return repository.save(patient);
    }
}