package com.example.hw1.service;

import com.example.hw1.entity.UserEntity;
import com.example.hw1.entity.enums.UserRole;
import com.example.hw1.exception.InvalidUsernameException;
import com.example.hw1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public void registerNewUser(String firstName, String lastName, String username, String password, UserRole userRole)
            throws InvalidUsernameException {

        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isPresent()) {
            throw new InvalidUsernameException("Username already exists.");
        }

        if (userRole == null) {
            userRole = UserRole.USER;
        }

        UserEntity userEntity = new UserEntity(
                firstName,
                lastName,
                username,
                passwordEncoder.encode(password),
                userRole
        );

        userRepository.save(userEntity);
    }

    public String login(String username, String password) throws Exception {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);

        return jwtService.generateJwtToken(optionalUser.get());
    }
}
