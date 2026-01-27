package com.example.hw1.service;

import com.example.hw1.client.BinanceMicroserviceClient;
import com.example.hw1.dto.DailyDataDto;
import com.example.hw1.dto.FetchRequestDto;
import com.example.hw1.entity.CurrencyEntity;
import com.example.hw1.entity.DailyDataEntity;
import com.example.hw1.repository.CurrencyRepository;
import com.example.hw1.repository.DailyDataRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class FetchMissingDataFilter {

    private static final Logger log = LoggerFactory.getLogger(FetchMissingDataFilter.class);

    private final BinanceMicroserviceClient binanceClient;
    private final CurrencyRepository currencyRepository;
    private final DailyDataRepository dailyDataRepository;

    public FetchMissingDataFilter(
            BinanceMicroserviceClient binanceClient,
            CurrencyRepository currencyRepository,
            DailyDataRepository dailyDataRepository) {

        this.binanceClient = binanceClient;
        this.currencyRepository = currencyRepository;
        this.dailyDataRepository = dailyDataRepository;
    }

    public List<DailyDataEntity> fetchAndSaveMissingData(List<FetchRequestDto> requests) {

        List<DailyDataEntity> allSaved = new ArrayList<>();

        for (FetchRequestDto request : requests) {

            String cmcSymbol = request.getSymbol();
            LocalDate from = request.getFromDate();
            LocalDate to = request.getToDate();

            CurrencyEntity currency = currencyRepository.findBySymbol(cmcSymbol)
                    .orElseThrow(() -> new IllegalStateException("Currency not found: " + cmcSymbol));

            log.info("Fetching Binance data for {} from {} to {}", cmcSymbol, from, to);

            // ✅ HTTP call to Binance microservice
            List<DailyDataDto> klines = binanceClient.fetchDailyData(List.of(request));

            log.info("Got {} records from Binance for {}", klines.size(), cmcSymbol);

            if (klines.isEmpty()) {
                continue;
            }

            List<DailyDataEntity> toSave = new ArrayList<>();

            for (DailyDataDto kline : klines) {

                LocalDate date = kline.getDate();
                if (date == null) {
                    continue; // safety
                }

                boolean exists = dailyDataRepository.existsByCurrencyAndDate(currency, date);
                if (exists) continue;

                DailyDataEntity entity = new DailyDataEntity();
                entity.setCurrency(currency);
                entity.setDate(date);
                entity.setOpenPrice(kline.getOpenPrice());
                entity.setHighPrice(kline.getHighPrice());
                entity.setLowPrice(kline.getLowPrice());
                entity.setClosePrice(kline.getClosePrice());
                entity.setVolume(kline.getVolume());

                toSave.add(entity);
            }

            if (!toSave.isEmpty()) {
                allSaved.addAll(dailyDataRepository.saveAll(toSave));
            }
        }

        return allSaved;
    }
}
