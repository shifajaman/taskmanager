package com.shifa.taskmanager.repository;

import com.shifa.taskmanager.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    // This method must exist
    Optional<AppUser> findByEmail(String email);
}