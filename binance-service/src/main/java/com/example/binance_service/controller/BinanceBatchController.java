package com.example.binance_service.controller;

import com.example.binance_service.dto.DailyDataDto;
import com.example.binance_service.dto.FetchRequestDto;
import com.example.binance_service.service.FetchMissingDataFilter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/binance")
public class BinanceBatchController {

    private final FetchMissingDataFilter filter;

    public BinanceBatchController(FetchMissingDataFilter filter) {
        this.filter = filter;
    }

    @PostMapping("/fetch")
    public List<DailyDataDto> fetch(@RequestBody List<FetchRequestDto> requests) {
        return filter.fetchDailyData(requests);
    }
}
