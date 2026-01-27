package com.example.hw1.controller;

import com.example.hw1.dto.DailyDataDto;
import com.example.hw1.entity.DailyDataEntity;
import com.example.hw1.repository.DailyDataRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/daily-data")
public class DailyDataController {

    private final DailyDataRepository dailyDataRepository;

    public DailyDataController(DailyDataRepository dailyDataRepository) {
        this.dailyDataRepository = dailyDataRepository;
    }

    @GetMapping("/{symbol}")
    public List<DailyDataDto> getAll(@PathVariable String symbol) {
        return dailyDataRepository.findAllByCurrencySymbol(symbol)
                .stream()
                .map(d -> new DailyDataDto(
                        d.getDate(),
                        d.getOpenPrice(),
                        d.getHighPrice(),
                        d.getLowPrice(),
                        d.getClosePrice(),
                        d.getVolume()
                ))
                .toList();
    }
}
