package com.example.binance_service.service;

import com.example.binance_service.dto.BinanceDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
public class BinanceService {

    private static final Logger log = LoggerFactory.getLogger(BinanceService.class);

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public BinanceService(
            RestTemplate restTemplate,
            @Value("${binance.api.base-url}") String baseUrl
    ) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<BinanceDto> getDailyKlines(String symbol, long startTime, long endTime) {

        try {
            String url = baseUrl
                    + "/api/v3/klines"
                    + "?symbol=" + symbol
                    + "&interval=1d"
                    + "&startTime=" + startTime
                    + "&endTime=" + endTime
                    + "&limit=1000";

            ResponseEntity<List<List<Object>>> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<>() {}
            );

            List<List<Object>> raw = response.getBody();
            if (raw == null) {
                return List.of();
            }

            return raw.stream()
                    .map(row -> {
                        BinanceDto dto = new BinanceDto();

                        dto.setOpenTime(Instant.ofEpochMilli(((Number) row.get(0)).longValue()));

                        dto.setOpen(new BigDecimal((String) row.get(1)));
                        dto.setHigh(new BigDecimal((String) row.get(2)));
                        dto.setLow(new BigDecimal((String) row.get(3)));
                        dto.setClose(new BigDecimal((String) row.get(4)));
                        dto.setVolume(new BigDecimal((String) row.get(5)));

                        return dto;
                    })
                    .toList();

        } catch (HttpStatusCodeException e) {
            int status = e.getStatusCode().value();
            String body = e.getResponseBodyAsString();

            if (status == 400 && body != null &&
                    (body.contains("Invalid symbol")
                            || body.contains("Illegal characters found in parameter 'symbol'"))) {

                log.warn("Skipping symbol on Binance (invalid or unsupported): {}, body={}", symbol, body);
                return List.of();
            }

            log.error("Binance API error for symbol={}, status={}, body={}", symbol, status, body);
            throw e;
        }
    }
}
