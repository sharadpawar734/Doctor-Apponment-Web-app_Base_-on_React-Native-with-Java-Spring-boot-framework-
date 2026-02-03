package com.example.Medikart.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "spe")
public class Speciality {

    @Id
    private String id;
    private String name;

    @DBRef
    private String speciality;
    private String phone;
    @DBRef
    private User user;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private float rating;
    private int consultations;
}
