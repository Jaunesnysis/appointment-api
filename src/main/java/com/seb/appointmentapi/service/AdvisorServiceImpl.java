package com.seb.appointmentapi.service;

import com.seb.appointmentapi.dto.AdvisorRequestDTO;
import com.seb.appointmentapi.dto.AdvisorResponseDTO;
import com.seb.appointmentapi.model.Advisor;
import com.seb.appointmentapi.repository.AdvisorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdvisorServiceImpl implements AdvisorService {

    private final AdvisorRepository repository;

    @Override
    public AdvisorResponseDTO create(AdvisorRequestDTO dto) {
        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Advisor with this email already exists");
        }
        Advisor advisor = new Advisor();
        advisor.setFirstName(dto.getFirstName());
        advisor.setLastName(dto.getLastName());
        advisor.setEmail(dto.getEmail());
        advisor.setSpecialization(dto.getSpecialization());
        return mapToResponse(repository.save(advisor));
    }

    @Override
    public AdvisorResponseDTO getById(Long id) {
        return mapToResponse(repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Advisor not found with id: " + id)));
    }

    @Override
    public List<AdvisorResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public AdvisorResponseDTO mapToResponse(Advisor advisor) {
        AdvisorResponseDTO dto = new AdvisorResponseDTO();
        dto.setId(advisor.getId());
        dto.setFirstName(advisor.getFirstName());
        dto.setLastName(advisor.getLastName());
        dto.setEmail(advisor.getEmail());
        dto.setSpecialization(advisor.getSpecialization());
        return dto;
    }
}