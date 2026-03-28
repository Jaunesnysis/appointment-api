package com.seb.appointmentapi.dto;

import lombok.Data;

@Data
public class AdvisorResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String specialization;
}