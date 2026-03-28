package com.seb.appointmentapi.repository;

import com.seb.appointmentapi.model.Appointment;
import com.seb.appointmentapi.enums.AppointmentStatus;
import com.seb.appointmentapi.enums.AppointmentTopic;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByAdvisorId(Long advisorId);
    List<Appointment> findByCustomerEmail(String email);
    List<Appointment> findByStatus(AppointmentStatus status);
    List<Appointment> findByTopic(AppointmentTopic topic);
    boolean existsByAdvisorIdAndAppointmentTimeAndStatusNot(
        Long advisorId,
        LocalDateTime appointmentTime,
        AppointmentStatus status
    );
}