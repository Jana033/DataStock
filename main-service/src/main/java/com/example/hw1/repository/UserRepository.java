package com.example.hw1.repository;

import com.example.hw1.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    List<UserEntity> findAllByFirstNameAndLastName(String firstName, String lastName);

    Optional<UserEntity> findByUsername(String username);

    boolean existsByUsername(String username);
}

