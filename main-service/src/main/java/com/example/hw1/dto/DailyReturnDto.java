package com.example.hw1.dto;

import java.time.LocalDate;

public class DailyReturnDto {
    private LocalDate date;
    private double dailyReturn;

    public DailyReturnDto(LocalDate date, double dailyReturn) {
        this.date = date;
        this.dailyReturn = dailyReturn;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getDailyReturn() {
        return dailyReturn;
    }
}
