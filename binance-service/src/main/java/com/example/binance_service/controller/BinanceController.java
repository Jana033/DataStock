package com.example.binance_service.controller;

import com.example.binance_service.dto.BinanceDto;
import com.example.binance_service.service.BinanceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/binance")
public class BinanceController {

    private final BinanceService binanceService;

    public BinanceController(BinanceService binanceService) {
        this.binanceService = binanceService;
    }

    // Example call:
    // GET http://localhost:8082/api/binance/klines?symbol=BTCUSDT&startTime=1690848000000&endTime=1691452800000
    @GetMapping("/klines")
    public List<BinanceDto> klines(
            @RequestParam String symbol,
            @RequestParam long startTime,
            @RequestParam long endTime
    ) {
        return binanceService.getDailyKlines(symbol, startTime, endTime);
    }
}
