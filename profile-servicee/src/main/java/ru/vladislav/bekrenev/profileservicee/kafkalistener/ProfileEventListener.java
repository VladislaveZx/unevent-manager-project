package ru.vladislav.bekrenev.profileservicee.kafkalistener;//package ru.vladislav.bekrenev.profileservice.kafkalistener;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Component;
//
//import ru.vladislav.bekrenev.profileservice.dto.ProfileDTO;
//import ru.vladislav.bekrenev.profileservice.service.ProfileService;
//
//import java.util.Map;
//
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class ProfileEventListener {
//
//    private final ProfileService profileService;
//
//    private final ObjectMapper objectMapper;
//
//    @KafkaListener(topics = "user.created", groupId = "profile-service-group")
//    public void handleEvent(ProfileDTO profileDTO) {
//        log.info("Received ProfileDTO: {}", profileDTO);
//        profileService.createProfile(profileDTO);
//    }
//
//}