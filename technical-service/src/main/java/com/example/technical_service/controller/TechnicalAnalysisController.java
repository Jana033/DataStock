package com.example.technical_service.controller;

import com.example.technical_service.dto.TechnicalAnalysisDto;
import com.example.technical_service.service.TechnicalAnalysisService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analysis")
public class TechnicalAnalysisController {

    private final TechnicalAnalysisService service;

    public TechnicalAnalysisController(TechnicalAnalysisService service) {
        this.service = service;
    }

    @GetMapping("/{symbol}/daily")
    public List<TechnicalAnalysisDto> daily(@PathVariable String symbol) {
        return service.calculateDaily(symbol);
    }

    @GetMapping("/{symbol}/weekly")
    public List<TechnicalAnalysisDto> weekly(@PathVariable String symbol) {
        return service.calculateWeekly(symbol);
    }

    @GetMapping("/{symbol}/monthly")
    public List<TechnicalAnalysisDto> monthly(@PathVariable String symbol) {
        return service.calculateMonthly(symbol);
    }
}
