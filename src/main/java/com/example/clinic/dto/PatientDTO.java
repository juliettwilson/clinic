package com.example.clinic.dto;

import lombok.Data;

@Data
public class PatientDTO {
    private Long id;
    private String name;
    private int age;
    private Long doctorId;
}
