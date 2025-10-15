package ru.vladislav.bekrenev.authenticationservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import ru.vladislav.bekrenev.authenticationservice.converter.ProfileDtoConverter;
import ru.vladislav.bekrenev.authenticationservice.converter.UserConverter;
import ru.vladislav.bekrenev.authenticationservice.dto.LoginRequestDTO;
import ru.vladislav.bekrenev.authenticationservice.dto.ProfileDTO;
import ru.vladislav.bekrenev.authenticationservice.dto.RegistrationRequestDTO;
import ru.vladislav.bekrenev.authenticationservice.model.User;
import ru.vladislav.bekrenev.authenticationservice.repository.UserRepository;

import java.net.URI;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    private final RestClient restClient;


    public ResponseEntity<User> register(RegistrationRequestDTO registrationRequestDTO) {

        User user = UserConverter
                .RegistrationRequestDtoToUser(registrationRequestDTO);

        userRepository.save(user);

        log.info("User created: {}", user);

        ProfileDTO profileDTO = ProfileDtoConverter
                .RegistrationRequestDtoToProfileDto(registrationRequestDTO);

        send(profileDTO);

        return ResponseEntity.created(URI.create("/api/users/" + user.getId()))
                .body(user);
    }

    public ResponseEntity<?> login(LoginRequestDTO loginRequestDTO) {

        Optional<User> optionalUser = userRepository
                .findByEmail(loginRequestDTO.getEmail());

        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        User user = optionalUser.get();

        if (!user.getPassword_hash().equals(loginRequestDTO.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        return ResponseEntity.ok(user);
    }

    private void send(ProfileDTO profileDTO) {
        restClient.post()
                .uri("http://localhost:8093/api/profiles/create")
                .body(profileDTO)
                .retrieve()
                .toEntity(ProfileDTO.class);
    }
}
