package com.currencyconverter.service;

import com.currencyconverter.model.ExchangeRateResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class ExchangeRateService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    // Fallback static exchange rates (relative to USD)
    private static final Map<String, Double> STATIC_RATES = new HashMap<>();

    static {
        STATIC_RATES.put("USD", 1.0);
        STATIC_RATES.put("EUR", 0.92);
        STATIC_RATES.put("GBP", 0.79);
        STATIC_RATES.put("JPY", 149.50);
        STATIC_RATES.put("INR", 83.12);
        STATIC_RATES.put("CAD", 1.36);
        STATIC_RATES.put("AUD", 1.53);
        STATIC_RATES.put("CHF", 0.88);
        STATIC_RATES.put("CNY", 7.24);
        STATIC_RATES.put("KRW", 1320.50);
        STATIC_RATES.put("MXN", 17.15);
        STATIC_RATES.put("BRL", 4.97);
        STATIC_RATES.put("SGD", 1.34);
        STATIC_RATES.put("HKD", 7.82);
        STATIC_RATES.put("SEK", 10.42);
        STATIC_RATES.put("NOK", 10.58);
        STATIC_RATES.put("DKK", 6.87);
        STATIC_RATES.put("NZD", 1.64);
        STATIC_RATES.put("ZAR", 18.65);
    }

    public ExchangeRateService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public Map<String, Double> getExchangeRates(String baseCurrency) {
        try {
            // Try to fetch from API
            String apiUrl = "https://open.er-api.com/v6/latest/" + baseCurrency;
            String response = restTemplate.getForObject(apiUrl, String.class);

            ExchangeRateResponse exchangeRateResponse = objectMapper.readValue(response, ExchangeRateResponse.class);

            if ("success".equals(exchangeRateResponse.getResult())) {
                return exchangeRateResponse.getConversion_rates();
            }
        } catch (Exception e) {
            System.out.println("API call failed, using static rates: " + e.getMessage());
        }

        // Return static rates converted to the requested base currency
        return convertStaticRates(baseCurrency);
    }

    private Map<String, Double> convertStaticRates(String baseCurrency) {
        Map<String, Double> convertedRates = new HashMap<>();
        Double baseRate = STATIC_RATES.get(baseCurrency);

        if (baseRate == null) {
            baseRate = 1.0;
        }

        for (Map.Entry<String, Double> entry : STATIC_RATES.entrySet()) {
            convertedRates.put(entry.getKey(), entry.getValue() / baseRate);
        }

        return convertedRates;
    }

    public double convert(String fromCurrency, String toCurrency, double amount) {
        Map<String, Double> rates = getExchangeRates(fromCurrency);
        Double rate = rates.get(toCurrency);

        if (rate == null) {
            throw new RuntimeException("Exchange rate not found for " + toCurrency);
        }

        return amount * rate;
    }

    public static Map<String, Double> getStaticRates() {
        return STATIC_RATES;
    }
}
