package com.seb.appointmentapi.service;

import com.seb.appointmentapi.dto.AdvisorRequestDTO;
import com.seb.appointmentapi.dto.AdvisorResponseDTO;
import java.util.List;

public interface AdvisorService {
    AdvisorResponseDTO create(AdvisorRequestDTO dto);
    AdvisorResponseDTO getById(Long id);
    List<AdvisorResponseDTO> getAll();
}