package com.example.Medikart.model;


import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "users")
public class User {

    private String id;
    private String name;
    private String email;
    private String phoneNumber;
    private List<UserRole> roles;

    public enum UserRole {
        USER,
        DOCTOR,
        ADMIN
    }
}
