package ru.vladislav.bekrenev.profileservicee.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.vladislav.bekrenev.profileservicee.converter.ProfileConverter;
import ru.vladislav.bekrenev.profileservicee.dto.ProfileDTO;
import ru.vladislav.bekrenev.profileservicee.model.Profile;
import ru.vladislav.bekrenev.profileservicee.repository.ProfileRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProfileService {

    private final ProfileRepository profileRepository;


    public ResponseEntity<?> createProfile(ProfileDTO profileDTO) {

        if (profileDTO == null) {
            log.info("ProfileDTO is null");
            return ResponseEntity.badRequest().build();
        }
        if (profileRepository.existsByPhone(profileDTO.getPhone())) {
            log.info("Phone already exists");
            return ResponseEntity.badRequest().build();
        }

        Profile profile = ProfileConverter.toEntity(profileDTO);

        profileRepository.save(profile);

        log.info("Profile created: {}", profile);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    public ResponseEntity<?> updateProfile(ProfileDTO profileDTO) {

    }
}
