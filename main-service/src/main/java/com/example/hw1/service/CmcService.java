package com.example.hw1.service;

import com.example.hw1.dto.CmcResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class CmcService {

        private final WebClient webClient;

        public CmcService(
                WebClient baseWebClient,
                @Value("${cmc.api.base-url}") String baseUrl,
                @Value("${cmc.api.key}") String apiKey
        ) {
            this.webClient = baseWebClient.mutate()
                    .baseUrl(baseUrl)
                    .defaultHeader("X-CMC_PRO_API_KEY", apiKey)
                    .build();
        }

        public CmcResponse getLatestListings(int start, int limit, String convert) {

            return webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/v1/cryptocurrency/listings/latest")
                            .queryParam("start", start)
                            .queryParam("limit", limit)
                            .queryParam("convert", convert)
                            .build())
                    .retrieve()
                    .bodyToMono(CmcResponse.class)
                    .block();
        }
    }


