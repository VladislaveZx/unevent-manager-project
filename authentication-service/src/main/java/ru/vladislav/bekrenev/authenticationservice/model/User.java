package ru.vladislav.bekrenev.authenticationservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password_hash;

    @Column(nullable = false)
    private Boolean is_active;

    @Column(nullable = false)
    private LocalDateTime created_at;

    private LocalDateTime updated_at;



    @PrePersist
    protected void onCreate() {
        created_at = LocalDateTime.now();
        is_active = true;
    }

    @PreUpdate
    protected void onUpdate() {
        updated_at = LocalDateTime.now();
    }
}
