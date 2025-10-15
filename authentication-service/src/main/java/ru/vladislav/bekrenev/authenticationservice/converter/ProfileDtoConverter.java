package ru.vladislav.bekrenev.authenticationservice.converter;

import ru.vladislav.bekrenev.authenticationservice.dto.ProfileDTO;
import ru.vladislav.bekrenev.authenticationservice.dto.RegistrationRequestDTO;

import java.time.LocalDateTime;

public class ProfileDtoConverter {

    public static ProfileDTO RegistrationRequestDtoToProfileDto(RegistrationRequestDTO registrationRequestDTO) {

        return ProfileDTO.builder()
                .phone(registrationRequestDTO.getPhone())
                .birthDate(registrationRequestDTO.getBirthDate())
                .firstName(registrationRequestDTO.getFirstName())
                .lastName(registrationRequestDTO.getLastName())
                .middleName(registrationRequestDTO.getMiddleName())
                .created_at(LocalDateTime.now())
                .updated_at(null)
                .build();
    }
}
