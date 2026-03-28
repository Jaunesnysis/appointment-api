package com.seb.appointmentapi.controller;

import com.seb.appointmentapi.dto.AppointmentRequestDTO;
import com.seb.appointmentapi.dto.AppointmentResponseDTO;
import com.seb.appointmentapi.enums.AppointmentStatus;
import com.seb.appointmentapi.enums.AppointmentTopic;
import com.seb.appointmentapi.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@Tag(name = "Appointment API", description = "Customer appointment booking and management")
public class AppointmentController {

    private final AppointmentService service;

    @Operation(summary = "Book a new appointment")
    @PostMapping
    public ResponseEntity<AppointmentResponseDTO> book(@Valid @RequestBody AppointmentRequestDTO dto) {
        return ResponseEntity.ok(service.book(dto));
    }

    @Operation(summary = "Get appointment by ID")
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @Operation(summary = "Get all appointments")
    @GetMapping
    public ResponseEntity<List<AppointmentResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @Operation(summary = "Get appointments by advisor")
    @GetMapping("/advisor/{advisorId}")
    public ResponseEntity<List<AppointmentResponseDTO>> getByAdvisor(@PathVariable Long advisorId) {
        return ResponseEntity.ok(service.getByAdvisor(advisorId));
    }

    @Operation(summary = "Get appointments by customer email")
    @GetMapping("/customer/{email}")
    public ResponseEntity<List<AppointmentResponseDTO>> getByCustomer(@PathVariable String email) {
        return ResponseEntity.ok(service.getByCustomerEmail(email));
    }

    @Operation(summary = "Get appointments by status")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<AppointmentResponseDTO>> getByStatus(@PathVariable AppointmentStatus status) {
        return ResponseEntity.ok(service.getByStatus(status));
    }

    @Operation(summary = "Get appointments by topic")
    @GetMapping("/topic/{topic}")
    public ResponseEntity<List<AppointmentResponseDTO>> getByTopic(@PathVariable AppointmentTopic topic) {
        return ResponseEntity.ok(service.getByTopic(topic));
    }

    @Operation(summary = "Cancel an appointment")
    @PostMapping("/{id}/cancel")
    public ResponseEntity<AppointmentResponseDTO> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancel(id));
    }

    @Operation(summary = "Complete an appointment")
    @PostMapping("/{id}/complete")
    public ResponseEntity<AppointmentResponseDTO> complete(@PathVariable Long id) {
        return ResponseEntity.ok(service.complete(id));
    }
}