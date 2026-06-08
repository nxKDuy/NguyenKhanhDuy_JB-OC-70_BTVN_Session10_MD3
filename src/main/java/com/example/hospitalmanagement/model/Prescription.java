package com.example.hospitalmanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Prescription {
    private Long id;
    private Long patientId;
    private Long doctorId;
    private String medicationDetails;
    private LocalDate prescribedDate;
}
