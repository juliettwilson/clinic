package com.example.clinic.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.clinic.entity.Patient;
import com.example.clinic.dto.PatientDTO;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(source = "doctor_id", target = "doctorId")
    PatientDTO toDto(Patient patient);

    @Mapping(source = "doctorId", target = "doctor_id")
    Patient toEntity(PatientDTO dto);
}
