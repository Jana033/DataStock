package com.example.binance_service.service;

import com.example.binance_service.dto.BinanceDto;
import com.example.binance_service.dto.DailyDataDto;
import com.example.binance_service.dto.FetchRequestDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

@Service
public class FetchMissingDataFilter {

    private static final Logger log = LoggerFactory.getLogger(FetchMissingDataFilter.class);

    private final BinanceService binanceService;

    public FetchMissingDataFilter(BinanceService binanceService) {
        this.binanceService = binanceService;
    }

    public List<DailyDataDto> fetchDailyData(List<FetchRequestDto> requests) {

        List<DailyDataDto> all = new ArrayList<>();

        for (FetchRequestDto request : requests) {
            String cmcSymbol = request.getSymbol();
            LocalDate from   = request.getFromDate();
            LocalDate to     = request.getToDate();

            String binanceSymbol = cmcSymbol + "USDT";
            log.info("Fetching Binance data for {} from {} to {}", binanceSymbol, from, to);

            LocalDate cursor = from;

            while (!cursor.isAfter(to)) {

                LocalDate chunkEnd = cursor.plusDays(999);
                if (chunkEnd.isAfter(to)) {
                    chunkEnd = to;
                }

                long startTime = cursor.atStartOfDay(ZoneOffset.UTC)
                        .toInstant()
                        .toEpochMilli();

                long endTime = chunkEnd.plusDays(1).atStartOfDay(ZoneOffset.UTC)
                        .toInstant()
                        .toEpochMilli();

                List<BinanceDto> klines =
                        binanceService.getDailyKlines(binanceSymbol, startTime, endTime);

                log.info("Got {} klines from Binance for {} ({} to {})",
                        klines.size(), binanceSymbol, cursor, chunkEnd);

                if (klines.isEmpty()) {
                    cursor = chunkEnd.plusDays(1);
                    continue;
                }

                for (BinanceDto kline : klines) {
                    LocalDate date = kline.getOpenTime()
                            .atZone(ZoneOffset.UTC)
                            .toLocalDate();

                    DailyDataDto dto = new DailyDataDto();
                    dto.setDate(date);
                    dto.setOpenPrice(kline.getOpen());
                    dto.setHighPrice(kline.getHigh());
                    dto.setLowPrice(kline.getLow());
                    dto.setClosePrice(kline.getClose());
                    dto.setVolume(kline.getVolume());

                    all.add(dto);
                }

                LocalDate lastDate = klines.get(klines.size() - 1)
                        .getOpenTime()
                        .atZone(ZoneOffset.UTC)
                        .toLocalDate();
                cursor = lastDate.plusDays(1);
            }
        }

        return all;
    }
}
