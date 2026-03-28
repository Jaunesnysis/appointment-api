package com.seb.appointmentapi.controller;

import com.seb.appointmentapi.dto.AdvisorRequestDTO;
import com.seb.appointmentapi.dto.AdvisorResponseDTO;
import com.seb.appointmentapi.service.AdvisorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/advisors")
@RequiredArgsConstructor
@Tag(name = "Advisor API", description = "Manage bank advisors")
public class AdvisorController {

    private final AdvisorService service;

    @Operation(summary = "Register a new advisor")
    @PostMapping
    public ResponseEntity<AdvisorResponseDTO> create(@Valid @RequestBody AdvisorRequestDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @Operation(summary = "Get advisor by ID")
    @GetMapping("/{id}")
    public ResponseEntity<AdvisorResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @Operation(summary = "Get all advisors")
    @GetMapping
    public ResponseEntity<List<AdvisorResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}