package com.example.hw1.data;

import com.example.hw1.entity.UserEntity;
import com.example.hw1.entity.enums.UserRole;
import com.example.hw1.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor

public class DataInitializer {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initialize() {
        Optional<UserEntity> optionalUser = userRepository.findByUsername("admin");
        if(optionalUser.isEmpty()) {
            UserEntity userEntity = new UserEntity("admin","admin","admin", passwordEncoder.encode("admin"), UserRole.ADMIN);
            userRepository.save(userEntity);
        }
    }
}
