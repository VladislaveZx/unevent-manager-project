package ru.vladislav.bekrenev.profileservicee.converter;

import ru.vladislav.bekrenev.profileservicee.dto.ProfileDTO;
import ru.vladislav.bekrenev.profileservicee.model.Profile;

import java.time.LocalDateTime;

public class ProfileConverter {

    public static Profile toEntity(ProfileDTO dto) {
        return Profile.builder()
                .firstName(dto.getFirstName())
                .middleName(dto.getMiddleName())
                .lastName(dto.getLastName())
                .phone(dto.getPhone())
                .birthDate(dto.getBirthDate())
                .createdAt(LocalDateTime.now())
                .build();
    }
}
