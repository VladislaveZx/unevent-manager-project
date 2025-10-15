package ru.vladislav.bekrenev.profileservicee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vladislav.bekrenev.profileservicee.model.Profile;


@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Boolean existsByPhone(String phone);
}
