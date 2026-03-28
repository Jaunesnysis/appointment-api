package com.seb.appointment_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.seb.appointmentapi", "com.seb.appointment_api"})
@EnableJpaRepositories(basePackages = "com.seb.appointmentapi.repository")
@EntityScan(basePackages = "com.seb.appointmentapi.model")
public class AppointmentApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(AppointmentApiApplication.class, args);
    }
}
