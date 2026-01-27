package com.example.hw1.controller;

import com.example.hw1.client.TechnicalAnalysisClient;
import com.example.hw1.dto.TechnicalAnalysisDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/analysis")
public class TechnicalAnalysisController {

    private final TechnicalAnalysisClient client;

    public TechnicalAnalysisController(TechnicalAnalysisClient client) {
        this.client = client;
    }

    @GetMapping("/{symbol}/daily")
    public List<TechnicalAnalysisDto> getDaily(@PathVariable String symbol) {
        return client.getDaily(symbol);
    }

    @GetMapping("/{symbol}/weekly")
    public List<TechnicalAnalysisDto> getWeekly(@PathVariable String symbol) {
        return client.getWeekly(symbol);
    }

    @GetMapping("/{symbol}/monthly")
    public List<TechnicalAnalysisDto> getMonthly(@PathVariable String symbol) {
        return client.getMonthly(symbol);
    }
}

