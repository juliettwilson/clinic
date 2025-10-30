package com.example.clinic.mapper;

import org.mapstruct.Mapper;
import com.example.clinic.entity.Doctor;
import com.example.clinic.dto.DoctorDTO;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    DoctorDTO toDto(Doctor doctor);
    Doctor toEntity(DoctorDTO dto);
}
