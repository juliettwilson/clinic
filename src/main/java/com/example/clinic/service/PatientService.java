package com.example.clinic.service;

import com.example.clinic.entity.Patient;
import com.example.clinic.repository.DoctorRepository;
import com.example.clinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public List<Patient> getAll() {

        return patientRepository.findAll();
    }

    public void create(Patient patient) {

        patientRepository.save(patient);
    }
}


