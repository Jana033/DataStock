package com.example.hw1.client;

import com.example.hw1.dto.DailyDataDto;
import com.example.hw1.dto.FetchRequestDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class BinanceMicroserviceClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public BinanceMicroserviceClient(
            RestTemplate restTemplate,
            @Value("${binance.service.url}") String baseUrl
    ) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<DailyDataDto> fetchDailyData(List<FetchRequestDto> requests) {

        HttpEntity<List<FetchRequestDto>> entity = new HttpEntity<>(requests);

        ResponseEntity<List<DailyDataDto>> response =
                restTemplate.exchange(
                        baseUrl + "/api/binance/fetch",
                        HttpMethod.POST,
                        entity,
                        new ParameterizedTypeReference<List<DailyDataDto>>() {}
                );

        return response.getBody() == null ? List.of() : response.getBody();
    }
}
