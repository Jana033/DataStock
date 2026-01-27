package com.example.hw1.controller;

import com.example.hw1.dto.DailyPriceDto;
import com.example.hw1.dto.DailyReturnDto;
import com.example.hw1.service.ChartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chart")
@CrossOrigin(origins = "http://localhost:3000")
public class ChartController {

    private final ChartService chartService;

    public ChartController(ChartService chartService) {
        this.chartService = chartService;
    }

    @GetMapping("/currency")
    public List<DailyPriceDto> getCurrencyPricesForYear(
            @RequestParam String symbol,
            @RequestParam int year    )
    {
        return chartService.getCurrencyPricesForYear(symbol, year);
    }

    @GetMapping("/chart/all")
    public List<DailyPriceDto> getAllDataForSymbol(@RequestParam String symbol) {
        return chartService.getAllPrices(symbol);
    }

    @GetMapping("/returns")
    public List<DailyReturnDto> getDailyReturns(@RequestParam String symbol) {
        return chartService.getDailyReturns(symbol);
    }


}
