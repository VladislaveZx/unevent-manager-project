package ru.vladislav.bekrenev.authenticationservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.vladislav.bekrenev.authenticationservice.dto.RegistrationRequestDTO;
import ru.vladislav.bekrenev.authenticationservice.service.UserService;

@RestController
@RequestMapping("api/authorization")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegistrationRequestDTO registrationRequestDTO) {
        return userService.register(registrationRequestDTO);
    }


}
