package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Table(name = "user_profile")
@Data
public class UserProfile {
    @Id
    @Column(name = "user_profile_id") // Назва в БД
    private String userProfileId;    // Назва в коді Java (camelCase)

    private String first_name;
    private String last_name;
    private String username;
    private String password;

    @Column(insertable = false, updatable = false)
    private OffsetDateTime created_at;
}