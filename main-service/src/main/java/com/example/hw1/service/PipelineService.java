package com.example.hw1.service;

import com.example.hw1.dto.FetchRequestDto;
import com.example.hw1.entity.CurrencyEntity;
import com.example.hw1.entity.DailyDataEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PipelineService {

        private final FetchTopCurrenciesFilter fetchTopCurrenciesFilter;
        private final LastSavedDateFilter lastSavedDateFilter;
        private final FetchMissingDataFilter fetchMissingDataFilter;

        public PipelineService(FetchTopCurrenciesFilter fetchTopCurrenciesFilter,
                               LastSavedDateFilter lastSavedDateFilter,
                               FetchMissingDataFilter fetchMissingDataFilter) {
            this.fetchTopCurrenciesFilter = fetchTopCurrenciesFilter;
            this.lastSavedDateFilter = lastSavedDateFilter;
            this.fetchMissingDataFilter = fetchMissingDataFilter;
        }

        public List<DailyDataEntity> runPipeline(int start, int limit, String convert) {

            List<CurrencyEntity> currencies =
                    fetchTopCurrenciesFilter.fetchAndSaveTopCurrencies(start, limit, convert);

            List<FetchRequestDto> requests =
                    lastSavedDateFilter.buildFetchRequests(currencies);

            return fetchMissingDataFilter.fetchAndSaveMissingData(requests);
        }
    }


