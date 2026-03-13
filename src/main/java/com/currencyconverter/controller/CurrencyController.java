package com.currencyconverter.controller;

import com.currencyconverter.service.ExchangeRateService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class CurrencyController {

    private final ExchangeRateService exchangeRateService;

    public CurrencyController(ExchangeRateService exchangeRateService) {
        this.exchangeRateService = exchangeRateService;
    }

    @GetMapping("/")
    public String index(Model model) {
        Map<String, Double> rates = exchangeRateService.getExchangeRates("USD");
        model.addAttribute("currencies", rates.keySet());
        return "index";
    }

    @PostMapping("/convert")
    public String convert(@RequestParam String fromCurrency,
            @RequestParam String toCurrency,
            @RequestParam double amount,
            Model model) {

        double result = exchangeRateService.convert(fromCurrency, toCurrency, amount);

        Map<String, Double> rates = exchangeRateService.getExchangeRates(fromCurrency);

        model.addAttribute("currencies", rates.keySet());
        model.addAttribute("fromCurrency", fromCurrency);
        model.addAttribute("toCurrency", toCurrency);
        model.addAttribute("amount", amount);
        model.addAttribute("result", result);

        return "index";
    }
}
