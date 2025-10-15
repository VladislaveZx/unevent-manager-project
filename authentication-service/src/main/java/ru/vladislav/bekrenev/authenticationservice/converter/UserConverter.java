package ru.vladislav.bekrenev.authenticationservice.converter;

import ru.vladislav.bekrenev.authenticationservice.dto.RegistrationRequestDTO;
import ru.vladislav.bekrenev.authenticationservice.model.User;

import java.time.LocalDateTime;

public class UserConverter {

    public static User RegistrationRequestDtoToUser(RegistrationRequestDTO registrationRequestDTO) {
        return User.builder()
                .email(registrationRequestDTO.getEmail())
                .password_hash(registrationRequestDTO.getPassword())
                .updated_at(null)
                .created_at(LocalDateTime.now())
                .is_active(true)
                .build();
    }

}
