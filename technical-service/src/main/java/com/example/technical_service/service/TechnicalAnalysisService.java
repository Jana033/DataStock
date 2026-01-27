package com.example.technical_service.service;

import com.example.technical_service.client.DailyDataClient;
import com.example.technical_service.dto.DailyDataDto;
import com.example.technical_service.dto.TechnicalAnalysisDto;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.IsoFields;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class TechnicalAnalysisService {

    private final DailyDataClient dailyDataClient;

    public TechnicalAnalysisService(DailyDataClient dailyDataClient) {
        this.dailyDataClient = dailyDataClient;
    }

    public List<TechnicalAnalysisDto> calculateDaily(String symbol) {

        List<DailyDataDto> entities =
                dailyDataClient.getDailyData(symbol);

        if (entities == null || entities.isEmpty()) {
            return List.of();
        }

        entities.sort(Comparator.comparing(DailyDataDto::getDate));

        int n = entities.size();
        double[] close = new double[n];
        double[] high  = new double[n];
        double[] low   = new double[n];
        double[] volume = new double[n];

        for (int i = 0; i < n; i++) {
            DailyDataDto e = entities.get(i);
            close[i]  = e.getClosePrice().doubleValue();
            high[i]   = e.getHighPrice().doubleValue();
            low[i]    = e.getLowPrice().doubleValue();
            volume[i] = e.getVolume().doubleValue();
        }

        Double[] sma20 = new Double[n];
        Double[] sma50 = new Double[n];
        for (int i = 0; i < n; i++) {
            sma20[i] = simpleMovingAverage(close, i, 20);
            sma50[i] = simpleMovingAverage(close, i, 50);
        }

        Double[] ema20 = exponentialMovingAverage(close, 20);
        Double[] ema50 = exponentialMovingAverage(close, 50);

        Double[] wma20 = new Double[n];
        for (int i = 0; i < n; i++) {
            wma20[i] = weightedMovingAverage(close, i, 20);
        }

        Double[] rsi14 = relativeStrengthIndex(close, 14);

        MacdResult macdResult = macd(close, 12, 26, 9);
        Double[] macdLine    = macdResult.macdLine;
        Double[] macdSignal  = macdResult.signalLine;

        Double[] bollUpper = new Double[n];
        Double[] bollLower = new Double[n];
        for (int i = 0; i < n; i++) {
            if (sma20[i] == null) {
                bollUpper[i] = null;
                bollLower[i] = null;
                continue;
            }
            Double std = standardDeviation(close, i, 20);
            if (std == null) {
                bollUpper[i] = null;
                bollLower[i] = null;
            } else {
                bollUpper[i] = sma20[i] + 2 * std;
                bollLower[i] = sma20[i] - 2 * std;
            }
        }

        StochResult stoch = stochasticOscillator(high, low, close, 14);
        Double[] stochK = stoch.k;
        Double[] stochD = stoch.d;

        Double[] cci20 = commodityChannelIndex(high, low, close, 20);

        Double[] volumeMa20 = new Double[n];
        for (int i = 0; i < n; i++) {
            volumeMa20[i] = simpleMovingAverage(volume, i, 20);
        }

        Double[] adx14 = adx(high, low, close, 14);

        List<TechnicalAnalysisDto> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            DailyDataDto e = entities.get(i);

            TechnicalAnalysisDto dto = new TechnicalAnalysisDto();
            dto.setDate(e.getDate());
            dto.setClosePrice(close[i]);

            dto.setSma20(sma20[i]);
            dto.setSma50(sma50[i]);
            dto.setEma20(ema20[i]);
            dto.setEma50(ema50[i]);
            dto.setWma20(wma20[i]);

            dto.setRsi14(rsi14[i]);
            dto.setMacd(macdLine[i]);
            dto.setMacdSignal(macdSignal[i]);

            dto.setBollingerUpper(bollUpper[i]);
            dto.setBollingerLower(bollLower[i]);

            dto.setStochasticK(stochK[i]);
            dto.setStochasticD(stochD[i]);

            dto.setCci(cci20[i]);
            dto.setVolumeMa20(volumeMa20[i]);
            dto.setAdx14(adx14[i]);

            dto.setSignal(calculateSignal(dto));

            result.add(dto);
        }

        return result;
    }

    public List<TechnicalAnalysisDto> calculateWeekly(String symbol) {

        List<DailyDataDto> daily =
                dailyDataClient.getDailyData(symbol);

        if (daily == null || daily.isEmpty()) {
            return List.of();
        }

        daily.sort(Comparator.comparing(DailyDataDto::getDate));

        List<Bar> weeks = aggregateToWeeklyBars(daily);
        int n = weeks.size();

        double[] close = new double[n];
        double[] high  = new double[n];
        double[] low   = new double[n];
        double[] volume = new double[n];
        LocalDate[] dates = new LocalDate[n];

        for (int i = 0; i < n; i++) {
            Bar b = weeks.get(i);
            close[i]  = b.close;
            high[i]   = b.high;
            low[i]    = b.low;
            volume[i] = b.volume;
            dates[i]  = b.date;
        }

        Double[] sma20 = new Double[n];
        Double[] sma50 = new Double[n];
        for (int i = 0; i < n; i++) {
            sma20[i] = simpleMovingAverage(close, i, 20);
            sma50[i] = simpleMovingAverage(close, i, 50);
        }

        Double[] ema20 = exponentialMovingAverage(close, 20);
        Double[] ema50 = exponentialMovingAverage(close, 50);

        Double[] wma20 = new Double[n];
        for (int i = 0; i < n; i++) {
            wma20[i] = weightedMovingAverage(close, i, 20);
        }

        Double[] rsi14 = relativeStrengthIndex(close, 14);

        MacdResult macdResult = macd(close, 12, 26, 9);
        Double[] macdLine    = macdResult.macdLine;
        Double[] macdSignal  = macdResult.signalLine;

        Double[] bollUpper = new Double[n];
        Double[] bollLower = new Double[n];
        for (int i = 0; i < n; i++) {
            if (sma20[i] == null) {
                bollUpper[i] = null;
                bollLower[i] = null;
                continue;
            }
            Double std = standardDeviation(close, i, 20);
            if (std == null) {
                bollUpper[i] = null;
                bollLower[i] = null;
            } else {
                bollUpper[i] = sma20[i] + 2 * std;
                bollLower[i] = sma20[i] - 2 * std;
            }
        }

        StochResult stoch = stochasticOscillator(high, low, close, 14);
        Double[] stochK = stoch.k;
        Double[] stochD = stoch.d;

        Double[] cci20 = commodityChannelIndex(high, low, close, 20);

        Double[] volumeMa20 = new Double[n];
        for (int i = 0; i < n; i++) {
            volumeMa20[i] = simpleMovingAverage(volume, i, 20);
        }

        Double[] adx14 = adx(high, low, close, 14);

        List<TechnicalAnalysisDto> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            TechnicalAnalysisDto dto = new TechnicalAnalysisDto();
            dto.setDate(dates[i]);
            dto.setClosePrice(close[i]);

            dto.setSma20(sma20[i]);
            dto.setSma50(sma50[i]);
            dto.setEma20(ema20[i]);
            dto.setEma50(ema50[i]);
            dto.setWma20(wma20[i]);

            dto.setRsi14(rsi14[i]);
            dto.setMacd(macdLine[i]);
            dto.setMacdSignal(macdSignal[i]);

            dto.setBollingerUpper(bollUpper[i]);
            dto.setBollingerLower(bollLower[i]);

            dto.setStochasticK(stochK[i]);
            dto.setStochasticD(stochD[i]);

            dto.setCci(cci20[i]);
            dto.setVolumeMa20(volumeMa20[i]);
            dto.setAdx14(adx14[i]);

            dto.setSignal(calculateSignal(dto));

            result.add(dto);
        }

        return result;
    }

    public List<TechnicalAnalysisDto> calculateMonthly(String symbol) {

        List<DailyDataDto> daily =
                dailyDataClient.getDailyData(symbol);

        if (daily == null || daily.isEmpty()) {
            return List.of();
        }

        daily.sort(Comparator.comparing(DailyDataDto::getDate));

        List<Bar> months = aggregateToMonthlyBars(daily);
        int n = months.size();

        double[] close = new double[n];
        double[] high  = new double[n];
        double[] low   = new double[n];
        double[] volume = new double[n];
        LocalDate[] dates = new LocalDate[n];

        for (int i = 0; i < n; i++) {
            Bar b = months.get(i);
            close[i]  = b.close;
            high[i]   = b.high;
            low[i]    = b.low;
            volume[i] = b.volume;
            dates[i]  = b.date;
        }

        Double[] sma20 = new Double[n];
        Double[] sma50 = new Double[n];
        for (int i = 0; i < n; i++) {
            sma20[i] = simpleMovingAverage(close, i, 20);
            sma50[i] = simpleMovingAverage(close, i, 50);
        }

        Double[] ema20 = exponentialMovingAverage(close, 20);
        Double[] ema50 = exponentialMovingAverage(close, 50);

        Double[] wma20 = new Double[n];
        for (int i = 0; i < n; i++) {
            wma20[i] = weightedMovingAverage(close, i, 20);
        }

        Double[] rsi14 = relativeStrengthIndex(close, 14);

        MacdResult macdResult = macd(close, 12, 26, 9);
        Double[] macdLine    = macdResult.macdLine;
        Double[] macdSignal  = macdResult.signalLine;

        Double[] bollUpper = new Double[n];
        Double[] bollLower = new Double[n];
        for (int i = 0; i < n; i++) {
            if (sma20[i] == null) {
                bollUpper[i] = null;
                bollLower[i] = null;
                continue;
            }
            Double std = standardDeviation(close, i, 20);
            if (std == null) {
                bollUpper[i] = null;
                bollLower[i] = null;
            } else {
                bollUpper[i] = sma20[i] + 2 * std;
                bollLower[i] = sma20[i] - 2 * std;
            }
        }

        StochResult stoch = stochasticOscillator(high, low, close, 14);
        Double[] stochK = stoch.k;
        Double[] stochD = stoch.d;

        Double[] cci20 = commodityChannelIndex(high, low, close, 20);

        Double[] volumeMa20 = new Double[n];
        for (int i = 0; i < n; i++) {
            volumeMa20[i] = simpleMovingAverage(volume, i, 20);
        }

        Double[] adx14 = adx(high, low, close, 14);

        List<TechnicalAnalysisDto> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            TechnicalAnalysisDto dto = new TechnicalAnalysisDto();
            dto.setDate(dates[i]);
            dto.setClosePrice(close[i]);

            dto.setSma20(sma20[i]);
            dto.setSma50(sma50[i]);
            dto.setEma20(ema20[i]);
            dto.setEma50(ema50[i]);
            dto.setWma20(wma20[i]);

            dto.setRsi14(rsi14[i]);
            dto.setMacd(macdLine[i]);
            dto.setMacdSignal(macdSignal[i]);

            dto.setBollingerUpper(bollUpper[i]);
            dto.setBollingerLower(bollLower[i]);

            dto.setStochasticK(stochK[i]);
            dto.setStochasticD(stochD[i]);

            dto.setCci(cci20[i]);
            dto.setVolumeMa20(volumeMa20[i]);
            dto.setAdx14(adx14[i]);

            dto.setSignal(calculateSignal(dto));

            result.add(dto);
        }

        return result;
    }


    // ===== Aggregations (same logic) =====

    private List<Bar> aggregateToWeeklyBars(List<DailyDataDto> entities) {
        List<Bar> weeks = new ArrayList<>();
        if (entities.isEmpty()) return weeks;

        DailyDataDto first = entities.get(0);
        LocalDate currentDate = first.getDate();
        int currentWeek = currentDate.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
        int currentYear = currentDate.get(IsoFields.WEEK_BASED_YEAR);

        double open = first.getOpenPrice().doubleValue();
        double high = first.getHighPrice().doubleValue();
        double low  = first.getLowPrice().doubleValue();
        double close = first.getClosePrice().doubleValue();
        double volume = first.getVolume().doubleValue();

        LocalDate barDate = currentDate;

        for (int i = 1; i < entities.size(); i++) {
            DailyDataDto e = entities.get(i);
            LocalDate d = e.getDate();

            int week = d.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
            int year = d.get(IsoFields.WEEK_BASED_YEAR);

            if (week != currentWeek || year != currentYear) {
                weeks.add(new Bar(barDate, open, high, low, close, volume));

                currentWeek = week;
                currentYear = year;

                open = e.getOpenPrice().doubleValue();
                high = e.getHighPrice().doubleValue();
                low  = e.getLowPrice().doubleValue();
                volume = e.getVolume().doubleValue();
            } else {
                high = Math.max(high, e.getHighPrice().doubleValue());
                low  = Math.min(low,  e.getLowPrice().doubleValue());
                volume += e.getVolume().doubleValue();
            }

            close = e.getClosePrice().doubleValue();
            barDate = d;
        }

        weeks.add(new Bar(barDate, open, high, low, close, volume));

        return weeks;
    }

    private List<Bar> aggregateToMonthlyBars(List<DailyDataDto> entities) {
        List<Bar> months = new ArrayList<>();
        if (entities.isEmpty()) return months;

        DailyDataDto first = entities.get(0);
        LocalDate currentDate = first.getDate();
        int currentYear = currentDate.getYear();
        int currentMonth = currentDate.getMonthValue();

        double open = first.getOpenPrice().doubleValue();
        double high = first.getHighPrice().doubleValue();
        double low  = first.getLowPrice().doubleValue();
        double close = first.getClosePrice().doubleValue();
        double volume = first.getVolume().doubleValue();

        LocalDate barDate = currentDate;

        for (int i = 1; i < entities.size(); i++) {
            DailyDataDto e = entities.get(i);
            LocalDate d = e.getDate();

            int year = d.getYear();
            int month = d.getMonthValue();

            if (year != currentYear || month != currentMonth) {
                months.add(new Bar(barDate, open, high, low, close, volume));

                currentYear = year;
                currentMonth = month;

                open = e.getOpenPrice().doubleValue();
                high = e.getHighPrice().doubleValue();
                low  = e.getLowPrice().doubleValue();
                volume = e.getVolume().doubleValue();
            } else {
                high = Math.max(high, e.getHighPrice().doubleValue());
                low  = Math.min(low,  e.getLowPrice().doubleValue());
                volume += e.getVolume().doubleValue();
            }

            close = e.getClosePrice().doubleValue();
            barDate = d;
        }

        months.add(new Bar(barDate, open, high, low, close, volume));

        return months;
    }


    // ===== Helpers (unchanged) =====

    private Double simpleMovingAverage(double[] values, int endIndex, int period) {
        if (endIndex + 1 < period) return null;
        double sum = 0.0;
        for (int i = endIndex - period + 1; i <= endIndex; i++) {
            sum += values[i];
        }
        return sum / period;
    }

    private Double weightedMovingAverage(double[] values, int endIndex, int period) {
        if (endIndex + 1 < period) return null;
        double numerator = 0.0;
        int weightSum = 0;
        int weight = 1;
        for (int i = endIndex - period + 1; i <= endIndex; i++) {
            numerator += values[i] * weight;
            weightSum += weight;
            weight++;
        }
        return numerator / weightSum;
    }

    private Double standardDeviation(double[] values, int endIndex, int period) {
        if (endIndex + 1 < period) return null;
        Double mean = simpleMovingAverage(values, endIndex, period);
        if (mean == null) return null;

        double sumSq = 0.0;
        for (int i = endIndex - period + 1; i <= endIndex; i++) {
            double diff = values[i] - mean;
            sumSq += diff * diff;
        }
        return Math.sqrt(sumSq / period);
    }

    private Double[] exponentialMovingAverage(double[] values, int period) {
        int n = values.length;
        Double[] ema = new Double[n];
        if (n < period) return ema;

        double k = 2.0 / (period + 1);

        double sum = 0.0;
        for (int i = 0; i < period; i++) {
            sum += values[i];
        }
        ema[period - 1] = sum / period;

        for (int i = period; i < n; i++) {
            ema[i] = values[i] * k + ema[i - 1] * (1 - k);
        }

        return ema;
    }

    private Double[] relativeStrengthIndex(double[] close, int period) {
        int n = close.length;
        Double[] rsi = new Double[n];
        if (n <= period) return rsi;

        double gain = 0.0;
        double loss = 0.0;

        for (int i = 1; i <= period; i++) {
            double diff = close[i] - close[i - 1];
            if (diff >= 0) gain += diff;
            else loss -= diff;
        }

        gain /= period;
        loss /= period;
        rsi[period] = computeRsiFromAvg(gain, loss);

        for (int i = period + 1; i < n; i++) {
            double diff = close[i] - close[i - 1];
            double currentGain = diff > 0 ? diff : 0.0;
            double currentLoss = diff < 0 ? -diff : 0.0;

            gain = (gain * (period - 1) + currentGain) / period;
            loss = (loss * (period - 1) + currentLoss) / period;

            rsi[i] = computeRsiFromAvg(gain, loss);
        }

        return rsi;
    }

    private Double computeRsiFromAvg(double avgGain, double avgLoss) {
        if (avgLoss == 0) {
            return 100.0;
        }
        double rs = avgGain / avgLoss;
        return 100.0 - (100.0 / (1.0 + rs));
    }

    private MacdResult macd(double[] close, int fastPeriod, int slowPeriod, int signalPeriod) {
        int n = close.length;
        Double[] fast = exponentialMovingAverage(close, fastPeriod);
        Double[] slow = exponentialMovingAverage(close, slowPeriod);

        Double[] macd = new Double[n];
        for (int i = 0; i < n; i++) {
            if (fast[i] == null || slow[i] == null) {
                macd[i] = null;
            } else {
                macd[i] = fast[i] - slow[i];
            }
        }

        Double[] signal = emaOnSeries(macd, signalPeriod);

        MacdResult res = new MacdResult();
        res.macdLine = macd;
        res.signalLine = signal;
        return res;
    }

    private Double[] emaOnSeries(Double[] values, int period) {
        int n = values.length;
        Double[] ema = new Double[n];
        double k = 2.0 / (period + 1);

        int start = -1;
        int count = 0;
        double sum = 0.0;

        for (int i = 0; i < n; i++) {
            if (values[i] == null) continue;
            sum += values[i];
            count++;
            if (count == period) {
                start = i;
                break;
            }
        }
        if (start == -1) return ema;

        ema[start] = sum / period;

        for (int i = start + 1; i < n; i++) {
            if (values[i] == null) {
                ema[i] = ema[i - 1];
            } else {
                ema[i] = values[i] * k + ema[i - 1] * (1 - k);
            }
        }
        return ema;
    }

    private StochResult stochasticOscillator(double[] high, double[] low, double[] close, int period) {
        int n = close.length;
        Double[] k = new Double[n];
        Double[] d = new Double[n];

        for (int i = 0; i < n; i++) {
            if (i + 1 < period) {
                k[i] = null;
                continue;
            }

            double highestHigh = Double.NEGATIVE_INFINITY;
            double lowestLow   = Double.POSITIVE_INFINITY;

            for (int j = i - period + 1; j <= i; j++) {
                highestHigh = Math.max(highestHigh, high[j]);
                lowestLow   = Math.min(lowestLow, low[j]);
            }

            double denom = (highestHigh - lowestLow);
            if (denom == 0) {
                k[i] = null;
            } else {
                k[i] = (close[i] - lowestLow) / denom * 100.0;
            }
        }

        for (int i = 0; i < n; i++) {
            if (k[i] == null || i < 2) {
                d[i] = null;
            } else {
                double sum = 0.0;
                int count = 0;
                for (int j = i - 2; j <= i; j++) {
                    if (k[j] != null) {
                        sum += k[j];
                        count++;
                    }
                }
                d[i] = (count == 0) ? null : sum / count;
            }
        }

        StochResult res = new StochResult();
        res.k = k;
        res.d = d;
        return res;
    }

    private Double[] commodityChannelIndex(double[] high, double[] low, double[] close, int period) {
        int n = close.length;
        Double[] cci = new Double[n];
        if (n < period) return cci;

        double[] tp = new double[n];
        for (int i = 0; i < n; i++) {
            tp[i] = (high[i] + low[i] + close[i]) / 3.0;
        }

        for (int i = 0; i < n; i++) {
            if (i + 1 < period) {
                cci[i] = null;
                continue;
            }

            double smaTp = 0.0;
            for (int j = i - period + 1; j <= i; j++) {
                smaTp += tp[j];
            }
            smaTp /= period;

            double meanDev = 0.0;
            for (int j = i - period + 1; j <= i; j++) {
                meanDev += Math.abs(tp[j] - smaTp);
            }
            meanDev /= period;

            if (meanDev == 0) {
                cci[i] = null;
            } else {
                cci[i] = (tp[i] - smaTp) / (0.015 * meanDev);
            }
        }

        return cci;
    }

    private Double[] adx(double[] high, double[] low, double[] close, int period) {
        int n = close.length;
        Double[] adx = new Double[n];
        if (n <= period + 1) return adx;

        double[] tr = new double[n];
        double[] plusDM = new double[n];
        double[] minusDM = new double[n];

        for (int i = 1; i < n; i++) {
            double highDiff = high[i] - high[i - 1];
            double lowDiff  = low[i - 1] - low[i];

            double tr1 = high[i] - low[i];
            double tr2 = Math.abs(high[i] - close[i - 1]);
            double tr3 = Math.abs(low[i] - close[i - 1]);
            tr[i] = Math.max(tr1, Math.max(tr2, tr3));

            plusDM[i]  = (highDiff > lowDiff && highDiff > 0) ? highDiff : 0.0;
            minusDM[i] = (lowDiff > highDiff && lowDiff > 0) ? lowDiff : 0.0;
        }

        double atr = 0.0;
        double plusDMSum = 0.0;
        double minusDMSum = 0.0;

        for (int i = 1; i <= period; i++) {
            atr += tr[i];
            plusDMSum += plusDM[i];
            minusDMSum += minusDM[i];
        }

        atr /= period;
        plusDMSum /= period;
        minusDMSum /= period;

        double[] dx = new double[n];

        double plusDI = 100.0 * (plusDMSum / atr);
        double minusDI = 100.0 * (minusDMSum / atr);
        dx[period] = 100.0 * Math.abs(plusDI - minusDI) / (plusDI + minusDI);

        for (int i = period + 1; i < n; i++) {
            atr = ((atr * (period - 1)) + tr[i]) / period;
            plusDMSum = ((plusDMSum * (period - 1)) + plusDM[i]) / period;
            minusDMSum = ((minusDMSum * (period - 1)) + minusDM[i]) / period;

            plusDI = 100.0 * (plusDMSum / atr);
            minusDI = 100.0 * (minusDMSum / atr);

            dx[i] = 100.0 * Math.abs(plusDI - minusDI) / (plusDI + minusDI);
        }

        int adxStart = period * 2;
        if (adxStart >= n) {
            return adx;
        }

        double adxVal = 0.0;
        int count = 0;
        for (int i = period; i < adxStart; i++) {
            adxVal += dx[i];
            count++;
        }
        adxVal /= count;
        adx[adxStart - 1] = adxVal;

        for (int i = adxStart; i < n; i++) {
            adxVal = ((adxVal * (period - 1)) + dx[i]) / period;
            adx[i] = adxVal;
        }

        return adx;
    }

    private String calculateSignal(TechnicalAnalysisDto dto) {
        if (dto.getMacd() == null || dto.getMacdSignal() == null || dto.getRsi14() == null) {
            return "HOLD";
        }

        double macd = dto.getMacd();
        double signal = dto.getMacdSignal();
        double rsi = dto.getRsi14();

        if (macd > signal && rsi < 70) {
            return "BUY";
        } else if (macd < signal && rsi > 30) {
            return "SELL";
        } else {
            return "HOLD";
        }
    }


    private static class MacdResult {
        Double[] macdLine;
        Double[] signalLine;
    }

    private static class StochResult {
        Double[] k;
        Double[] d;
    }

    private static class Bar {
        LocalDate date;
        double open;
        double high;
        double low;
        double close;
        double volume;

        public Bar(LocalDate date, double open, double high, double low, double close, double volume) {
            this.date = date;
            this.open = open;
            this.high = high;
            this.low = low;
            this.close = close;
            this.volume = volume;
        }
    }
}
