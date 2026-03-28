package com.seb.appointmentapi.service;

import com.seb.appointmentapi.dto.AppointmentRequestDTO;
import com.seb.appointmentapi.dto.AppointmentResponseDTO;
import com.seb.appointmentapi.dto.AdvisorResponseDTO;
import com.seb.appointmentapi.enums.AppointmentStatus;
import com.seb.appointmentapi.enums.AppointmentTopic;
import com.seb.appointmentapi.model.Advisor;
import com.seb.appointmentapi.model.Appointment;
import com.seb.appointmentapi.repository.AdvisorRepository;
import com.seb.appointmentapi.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AdvisorRepository advisorRepository;

    @Override
    public AppointmentResponseDTO book(AppointmentRequestDTO dto) {
        Advisor advisor = advisorRepository.findById(dto.getAdvisorId())
                .orElseThrow(() -> new RuntimeException("Advisor not found"));

        boolean isDoubleBooked = appointmentRepository
                .existsByAdvisorIdAndAppointmentTimeAndStatusNot(
                        dto.getAdvisorId(),
                        dto.getAppointmentTime(),
                        AppointmentStatus.CANCELLED
                );

        if (isDoubleBooked) {
            throw new RuntimeException("Advisor is not available at this time");
        }

        Appointment appointment = new Appointment();
        appointment.setCustomerName(dto.getCustomerName());
        appointment.setCustomerEmail(dto.getCustomerEmail());
        appointment.setCustomerPhone(dto.getCustomerPhone());
        appointment.setAdvisor(advisor);
        appointment.setAppointmentTime(dto.getAppointmentTime());
        appointment.setTopic(dto.getTopic());
        appointment.setNotes(dto.getNotes());

        return mapToResponse(appointmentRepository.save(appointment));
    }

    @Override
    public AppointmentResponseDTO getById(Long id) {
        return mapToResponse(findOrThrow(id));
    }

    @Override
    public AppointmentResponseDTO cancel(Long id) {
        Appointment appointment = findOrThrow(id);
        if (appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new RuntimeException("Cannot cancel a completed appointment");
        }
        appointment.setStatus(AppointmentStatus.CANCELLED);
        return mapToResponse(appointmentRepository.save(appointment));
    }

    @Override
    public AppointmentResponseDTO complete(Long id) {
        Appointment appointment = findOrThrow(id);
        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new RuntimeException("Cannot complete a cancelled appointment");
        }
        appointment.setStatus(AppointmentStatus.COMPLETED);
        return mapToResponse(appointmentRepository.save(appointment));
    }

    @Override
    public List<AppointmentResponseDTO> getAll() {
        return appointmentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponseDTO> getByAdvisor(Long advisorId) {
        return appointmentRepository.findByAdvisorId(advisorId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponseDTO> getByCustomerEmail(String email) {
        return appointmentRepository.findByCustomerEmail(email).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponseDTO> getByStatus(AppointmentStatus status) {
        return appointmentRepository.findByStatus(status).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponseDTO> getByTopic(AppointmentTopic topic) {
        return appointmentRepository.findByTopic(topic).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private Appointment findOrThrow(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
    }

    private AppointmentResponseDTO mapToResponse(Appointment a) {
        AppointmentResponseDTO dto = new AppointmentResponseDTO();
        dto.setId(a.getId());
        dto.setCustomerName(a.getCustomerName());
        dto.setCustomerEmail(a.getCustomerEmail());
        dto.setCustomerPhone(a.getCustomerPhone());
        dto.setAppointmentTime(a.getAppointmentTime());
        dto.setTopic(a.getTopic());
        dto.setStatus(a.getStatus());
        dto.setNotes(a.getNotes());
        dto.setCreatedAt(a.getCreatedAt());

        AdvisorResponseDTO advisorDTO = new AdvisorResponseDTO();
        advisorDTO.setId(a.getAdvisor().getId());
        advisorDTO.setFirstName(a.getAdvisor().getFirstName());
        advisorDTO.setLastName(a.getAdvisor().getLastName());
        advisorDTO.setEmail(a.getAdvisor().getEmail());
        advisorDTO.setSpecialization(a.getAdvisor().getSpecialization());
        dto.setAdvisor(advisorDTO);

        return dto;
    }
}