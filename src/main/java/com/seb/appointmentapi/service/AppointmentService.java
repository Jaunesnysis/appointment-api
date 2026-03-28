package com.seb.appointmentapi.service;

import com.seb.appointmentapi.dto.AppointmentRequestDTO;
import com.seb.appointmentapi.dto.AppointmentResponseDTO;
import com.seb.appointmentapi.enums.AppointmentStatus;
import com.seb.appointmentapi.enums.AppointmentTopic;
import java.util.List;

public interface AppointmentService {
    AppointmentResponseDTO book(AppointmentRequestDTO dto);
    AppointmentResponseDTO getById(Long id);
    AppointmentResponseDTO cancel(Long id);
    AppointmentResponseDTO complete(Long id);
    List<AppointmentResponseDTO> getAll();
    List<AppointmentResponseDTO> getByAdvisor(Long advisorId);
    List<AppointmentResponseDTO> getByCustomerEmail(String email);
    List<AppointmentResponseDTO> getByStatus(AppointmentStatus status);
    List<AppointmentResponseDTO> getByTopic(AppointmentTopic topic);
}