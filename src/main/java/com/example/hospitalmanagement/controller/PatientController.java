package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.dto.ApiResponse;
import com.example.hospitalmanagement.model.Patient;
import com.example.hospitalmanagement.model.Prescription;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    // Bài tập 3: Lấy một đơn thuốc cụ thể của một bệnh nhân cụ thể
    @GetMapping("/{patientId}/prescriptions/{prescriptionId}")
    public ApiResponse<Prescription> getPrescription(
            @PathVariable Long patientId, 
            @PathVariable Long prescriptionId) {
        
        Prescription prescription = new Prescription(
            prescriptionId, patientId, 1L, "Paracetamol 500mg, 2 times a day", LocalDate.now()
        );
        return ApiResponse.success(prescription);
    }

    // Bài tập 3: Thêm một đơn thuốc mới cho bệnh nhân
    @PostMapping("/{patientId}/prescriptions")
    public ApiResponse<Prescription> createPrescription(
            @PathVariable Long patientId, 
            @RequestBody Prescription prescription) {
        
        if (prescription.getMedicationDetails() == null) {
            throw new IllegalArgumentException("Medication details cannot be empty");
        }
        
        prescription.setId(10L);
        prescription.setPatientId(patientId);
        prescription.setPrescribedDate(LocalDate.now());
        
        return ApiResponse.success(prescription);
    }

    // Mock patient endpoint to simulate TH4
    @PostMapping
    public ApiResponse<Patient> createPatient(@RequestBody Patient patient) {
        if (patient.getAge() < 0) { // TH4: Dữ liệu không hợp lệ về mặt logic
            throw new IllegalArgumentException("Patient age cannot be negative");
        }
        patient.setId(1L);
        return ApiResponse.success(patient);
    }
}
