package com.seb.appointmentapi.dto;

import com.seb.appointmentapi.enums.AppointmentStatus;
import com.seb.appointmentapi.enums.AppointmentTopic;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AppointmentResponseDTO {
    private Long id;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private AdvisorResponseDTO advisor;
    private LocalDateTime appointmentTime;
    private AppointmentTopic topic;
    private AppointmentStatus status;
    private String notes;
    private LocalDateTime createdAt;
}