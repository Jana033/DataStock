package com.example.technical_service.repository;

import com.example.technical_service.entity.CurrencyEntity;
import com.example.technical_service.entity.DailyDataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DailyDataRepository extends JpaRepository<DailyDataEntity, Long> {

    Optional<DailyDataEntity> findTopByCurrencyOrderByDateDesc(CurrencyEntity currency);

    boolean existsByCurrencyAndDate(CurrencyEntity currency, LocalDate date);

    @Query("SELECT d FROM DailyDataEntity d " +
            "WHERE d.currency.symbol = :symbol " +
            "AND d.date BETWEEN :start AND :end " +
            "ORDER BY d.date")
    List<DailyDataEntity> findForSymbolInPeriod(@Param("symbol") String symbol,
                                                @Param("start") LocalDate start,
                                                @Param("end") LocalDate end);

    @Query("SELECT d FROM DailyDataEntity d WHERE d.currency.symbol = :symbol ORDER BY d.date")
    List<DailyDataEntity> findAllByCurrencySymbol( String symbol);

}

