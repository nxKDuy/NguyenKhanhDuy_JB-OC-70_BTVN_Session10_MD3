package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.dto.ApiResponse;
import com.example.hospitalmanagement.exception.ResourceNotFoundException;
import com.example.hospitalmanagement.model.Appointment;
import com.example.hospitalmanagement.model.Doctor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    // 1. Lấy danh sách toàn bộ bác sĩ
    @GetMapping
    public ApiResponse<List<Doctor>> getAllDoctors() {
        List<Doctor> doctors = Arrays.asList(
                new Doctor(1L, "Nguyen Van A", "Cardiology"),
                new Doctor(2L, "Tran Thi B", "Neurology")
        );
        ApiResponse.Meta meta = new ApiResponse.Meta(2, 1, 1);
        return ApiResponse.success(doctors, meta);
    }

    // 2. Lấy thông tin chi tiết một bác sĩ theo ID
    @GetMapping("/{id}")
    public ApiResponse<Doctor> getDoctorById(@PathVariable Long id) {
        if (id == 999) { // TH2: Resource Not Found test case
            throw new ResourceNotFoundException("Doctor not found with id " + id);
        }
        Doctor doctor = new Doctor(id, "Nguyen Van A", "Cardiology");
        return ApiResponse.success(doctor);
    }

    // 3. Thêm mới một bác sĩ
    @PostMapping
    public ApiResponse<Doctor> createDoctor(@RequestBody Doctor doctor) {
        if (doctor.getName() == null || doctor.getName().isEmpty()) { // TH1: Validation test case
            throw new IllegalArgumentException("Doctor name is required");
        }
        doctor.setId(3L);
        return ApiResponse.success(doctor);
    }

    // 4. Cập nhật thông tin bác sĩ
    @PutMapping("/{id}")
    public ApiResponse<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        doctor.setId(id);
        return ApiResponse.success(doctor);
    }

    // 5. Xóa bác sĩ khỏi hệ thống
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteDoctor(@PathVariable Long id) {
        return ApiResponse.success("Doctor deleted successfully");
    }

    // Bài tập 3: Lấy tất cả lịch hẹn của một bác sĩ cụ thể
    @GetMapping("/{doctorId}/appointments")
    public ApiResponse<List<Appointment>> getAppointmentsByDoctorId(@PathVariable Long doctorId) {
        List<Appointment> appointments = Arrays.asList(
                new Appointment(1L, doctorId, 101L, LocalDateTime.now().plusDays(1), "SCHEDULED"),
                new Appointment(2L, doctorId, 102L, LocalDateTime.now().plusDays(2), "SCHEDULED")
        );
        return ApiResponse.success(appointments);
    }
}
