package com.example.hw1.service;

import com.example.hw1.dto.CmcCurrencyDto;
import com.example.hw1.dto.CmcResponse;
import com.example.hw1.entity.CurrencyEntity;
import com.example.hw1.repository.CurrencyRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FetchTopCurrenciesFilter {

    private final CmcService cmcService;
    private final CurrencyRepository currencyRepository;

    public FetchTopCurrenciesFilter(CmcService cmcService,
                                    CurrencyRepository currencyRepository) {
        this.cmcService = cmcService;
        this.currencyRepository = currencyRepository;
    }

    public List<CurrencyEntity> fetchAndSaveTopCurrencies(int start, int limit, String convert) {

        int pageSize = 200;
        int currentStart = start;
        int remaining = limit;

        List<CmcCurrencyDto> allDtos = new ArrayList<>();

        while (remaining > 0) {
            int thisLimit = Math.min(pageSize, remaining);

            CmcResponse response =
                    cmcService.getLatestListings(currentStart, thisLimit, convert);

            if (response.getData() == null || response.getData().isEmpty()) {
                break;
            }

            allDtos.addAll(response.getData());

            currentStart += thisLimit;
            remaining -= thisLimit;
        }

        return allDtos.stream()
                .map(this::ensureCurrencyExists)
                .collect(Collectors.toList());
    }

    private CurrencyEntity ensureCurrencyExists(CmcCurrencyDto dto) {
        String symbol = dto.getSymbol();
        String name = dto.getName();

        Optional<CurrencyEntity> existing = currencyRepository.findBySymbol(symbol);

        if (existing.isPresent()) {
            return existing.get();
        }

        CurrencyEntity entity = new CurrencyEntity();
        entity.setSymbol(symbol);
        entity.setName(name);

        return currencyRepository.save(entity);
    }
}
