package com.example.hw1.dto;

import java.util.List;

public class CmcResponse {

    private List<CmcCurrencyDto> data;

        public List<CmcCurrencyDto> getData() {
            return data;
        }

        public void setData(List<CmcCurrencyDto> data) {
            this.data = data;
        }
    }


