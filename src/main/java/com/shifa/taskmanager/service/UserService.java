// src/main/java/com/shifa/taskmanager/service/UserService.java
package com.shifa.taskmanager.service;

import com.shifa.taskmanager.model.AppUser;
import com.shifa.taskmanager.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    @Autowired private AppUserRepository userRepo;
    @Autowired private PasswordEncoder encoder;  // ← MUST be injected

    // Register user with ENCRYPTED password
    public void registerUser(AppUser user) {
        user.setPassword(encoder.encode(user.getPassword()));  // ← ENCODE HERE
        userRepo.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepo.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}