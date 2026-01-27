package com.example.hw1.client;

import com.example.hw1.dto.TechnicalAnalysisDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class TechnicalAnalysisClient {

        private final RestTemplate restTemplate;
        private final String baseUrl;

        public TechnicalAnalysisClient(
                RestTemplate restTemplate,
                @Value("${technical.service.url}") String baseUrl) {
            this.restTemplate = restTemplate;
            this.baseUrl = baseUrl;

            System.out.println("TechnicalAnalysisClient baseUrl = " + baseUrl);
        }

        public List<TechnicalAnalysisDto> getDaily(String symbol) {
            return call("/daily", symbol);
        }

        public List<TechnicalAnalysisDto> getWeekly(String symbol) {
            return call("/weekly", symbol);
        }

        public List<TechnicalAnalysisDto> getMonthly(String symbol) {
            return call("/monthly", symbol);
        }


    private List<TechnicalAnalysisDto> call(String type, String symbol) {
        ResponseEntity<List<TechnicalAnalysisDto>> response =
                restTemplate.exchange(
                        baseUrl + "/api/analysis/" + symbol + type,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<List<TechnicalAnalysisDto>>() {}
                );

        return response.getBody() == null ? List.of() : response.getBody();
    }

}


