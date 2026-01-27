package com.example.hw1.service;

import com.example.hw1.entity.UserEntity;
import com.example.hw1.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoadUserService implements UserDetailsService {

    private final UserRepository userRepository;

    public LoadUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);
        if(optionalUser.isPresent())
        {
            return optionalUser.get();

        }
        else {
            throw new UsernameNotFoundException("User does not exist");
        }
    }
}
