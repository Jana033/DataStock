package com.example.hw1.service;

import com.example.hw1.dto.FetchRequestDto;
import com.example.hw1.entity.CurrencyEntity;
import com.example.hw1.entity.DailyDataEntity;
import com.example.hw1.repository.DailyDataRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LastSavedDateFilter {

        private final DailyDataRepository dailyDataRepository;

        public LastSavedDateFilter(DailyDataRepository dailyDataRepository) {
            this.dailyDataRepository = dailyDataRepository;
        }

        public List<FetchRequestDto> buildFetchRequests(List<CurrencyEntity> currencies) {
            LocalDate today = LocalDate.now();
            LocalDate tenYearsAgo = today.minusYears(10);

            return currencies.stream()
                    .map(currency -> {
                        Optional<DailyDataEntity> lastRecordOpt =
                                dailyDataRepository.findTopByCurrencyOrderByDateDesc(currency);

                        LocalDate fromDate = lastRecordOpt
                                .map(last -> last.getDate().plusDays(1))
                                .orElse(tenYearsAgo);

                        if (fromDate.isAfter(today)) {
                            return null;
                        }

                        FetchRequestDto request = new FetchRequestDto();
                        request.setSymbol(currency.getSymbol());
                        request.setFromDate(fromDate);
                        request.setToDate(today);

                        return request;
                    })
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }
    }


