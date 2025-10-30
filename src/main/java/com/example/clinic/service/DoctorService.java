package com.example.clinic.service;

import com.example.clinic.dto.DoctorDTO;
import com.example.clinic.repository.DoctorRepository;
import com.example.clinic.entity.Doctor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public List<Doctor> getAll() {
        return doctorRepository.findAll();
    }

    public void create(Doctor doctor) {
        doctorRepository.save(doctor);
    }

}
