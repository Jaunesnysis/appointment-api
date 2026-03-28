package com.seb.appointmentapi.repository;

import com.seb.appointmentapi.model.Advisor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AdvisorRepository extends JpaRepository<Advisor, Long> {
    Optional<Advisor> findByEmail(String email);
}