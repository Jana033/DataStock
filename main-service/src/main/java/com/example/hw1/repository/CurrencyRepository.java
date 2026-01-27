package com.example.hw1.repository;

import com.example.hw1.entity.CurrencyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface
CurrencyRepository extends JpaRepository<CurrencyEntity, Long> {

    Optional<CurrencyEntity> findBySymbol(String symbol);

    boolean existsBySymbol(String symbol);
}
