package com.example.technical_service.dto;

import java.time.LocalDate;

public class TechnicalAnalysisDto {

    private LocalDate date;
    private double closePrice;

    private Double sma20;
    private Double sma50;

    private Double ema20;
    private Double ema50;

    private Double wma20;

    private Double rsi14;

    private Double macd;
    private Double macdSignal;

    private Double bollingerUpper;
    private Double bollingerLower;

    private Double stochasticK;
    private Double stochasticD;

    private Double cci;

    private Double volumeMa20;

    private Double adx14;

    private String signal;


    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getClosePrice() { return closePrice; }
    public void setClosePrice(double closePrice) { this.closePrice = closePrice; }

    public Double getSma20() { return sma20; }
    public void setSma20(Double sma20) { this.sma20 = sma20; }

    public Double getSma50() { return sma50; }
    public void setSma50(Double sma50) { this.sma50 = sma50; }

    public Double getEma20() { return ema20; }
    public void setEma20(Double ema20) { this.ema20 = ema20; }

    public Double getEma50() { return ema50; }
    public void setEma50(Double ema50) { this.ema50 = ema50; }

    public Double getWma20() { return wma20; }
    public void setWma20(Double wma20) { this.wma20 = wma20; }

    public Double getRsi14() { return rsi14; }
    public void setRsi14(Double rsi14) { this.rsi14 = rsi14; }

    public Double getMacd() { return macd; }
    public void setMacd(Double macd) { this.macd = macd; }

    public Double getMacdSignal() { return macdSignal; }
    public void setMacdSignal(Double macdSignal) { this.macdSignal = macdSignal; }

    public Double getBollingerUpper() { return bollingerUpper; }
    public void setBollingerUpper(Double bollingerUpper) { this.bollingerUpper = bollingerUpper; }

    public Double getBollingerLower() { return bollingerLower; }
    public void setBollingerLower(Double bollingerLower) { this.bollingerLower = bollingerLower; }

    public Double getStochasticK() { return stochasticK; }
    public void setStochasticK(Double stochasticK) { this.stochasticK = stochasticK; }

    public Double getStochasticD() { return stochasticD; }
    public void setStochasticD(Double stochasticD) { this.stochasticD = stochasticD; }

    public Double getCci() { return cci; }
    public void setCci(Double cci) { this.cci = cci; }

    public Double getVolumeMa20() { return volumeMa20; }
    public void setVolumeMa20(Double volumeMa20) { this.volumeMa20 = volumeMa20; }

    public Double getAdx14() { return adx14; }
    public void setAdx14(Double adx14) { this.adx14 = adx14; }

    public String getSignal() { return signal; }
    public void setSignal(String signal) { this.signal = signal; }
}
