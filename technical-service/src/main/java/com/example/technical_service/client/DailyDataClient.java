package com.example.technical_service.client;

import com.example.technical_service.dto.DailyDataDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class DailyDataClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public DailyDataClient(RestTemplate restTemplate,
                              @Value("${hw1.service.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<DailyDataDto> getDailyData(String symbol) {
        ResponseEntity<List<DailyDataDto>> response =
                restTemplate.exchange(
                        baseUrl + "/api/daily-data/" + symbol,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {}
                );

        return response.getBody() == null ? List.of() : response.getBody();
    }
}
