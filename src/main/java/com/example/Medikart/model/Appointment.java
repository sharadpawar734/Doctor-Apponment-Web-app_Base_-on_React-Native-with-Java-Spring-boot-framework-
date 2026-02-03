package com.example.Medikart.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import  lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Collection;

@Data
@NoArgsConstructor
@AllArgsConstructor@Builder
@Document(collection = "appointments")
public class Appointment {

    @Id
    private String id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private AppointmentStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @DBRef
    private  User user;
    @DBRef
    private Patient patient;
    @DBRef
    private Docter docter;

    private enum AppointmentStatus {
        SCHEDULED,
        CANCELLED,
        COMPLETED,
        CONFIRMED,
    }
}
