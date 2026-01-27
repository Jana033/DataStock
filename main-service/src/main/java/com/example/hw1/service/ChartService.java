package com.example.hw1.service;

import com.example.hw1.dto.DailyPriceDto;
import com.example.hw1.dto.DailyReturnDto;
import com.example.hw1.entity.DailyDataEntity;
import com.example.hw1.repository.DailyDataRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ChartService {

    private final DailyDataRepository dailyDataRepository;

    public ChartService(DailyDataRepository dailyDataRepository) {
        this.dailyDataRepository = dailyDataRepository;
    }

    public List<DailyPriceDto> getCurrencyPricesForYear(String symbol, int year) {

        LocalDate start = LocalDate.of(year, 1, 1);
        LocalDate end = LocalDate.of(year, 12, 31);

        List<DailyDataEntity> data =
                dailyDataRepository.findForSymbolInPeriod(symbol, start, end);

        return data.stream()
                .map(d -> new DailyPriceDto(d.getDate(), d.getClosePrice()))
                .toList();
    }

    public List<DailyPriceDto> getAllPrices(String symbol) {
        List<DailyDataEntity> data = dailyDataRepository.findAllByCurrencySymbol(symbol);

        return data.stream()
                .map(d -> new DailyPriceDto(
                        d.getDate(),
                        d.getClosePrice()
                ))
                .toList();
    }

    public List<DailyReturnDto> getDailyReturns(String symbol) {
        List<DailyDataEntity> data = dailyDataRepository.findAllByCurrencySymbol(symbol);

        data.sort(Comparator.comparing(DailyDataEntity::getDate));

        List<DailyReturnDto> result = new ArrayList<>();

        for (int i = 1; i < data.size(); i++) {
            double yesterday = data.get(i - 1).getClosePrice().doubleValue();
            double today = data.get(i).getClosePrice().doubleValue();

            if (yesterday == 0) continue;

            double dailyReturn = ((today - yesterday) / yesterday) * 100.0;

            result.add(new DailyReturnDto(data.get(i).getDate(), dailyReturn));
        }

        return result;
    }



}
