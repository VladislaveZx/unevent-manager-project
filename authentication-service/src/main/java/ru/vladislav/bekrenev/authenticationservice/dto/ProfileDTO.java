package ru.vladislav.bekrenev.authenticationservice.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileDTO {

    private String firstName;

    private String middleName;

    private String lastName;

    private LocalDate birthDate;

    private String phone;

    private LocalDateTime updated_at;

    private LocalDateTime created_at;
}

