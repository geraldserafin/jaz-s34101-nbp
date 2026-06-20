package com.example.jaz34101nbp;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CurrencyRatesController {
    private final NbpClient nbpClient;
    private final CurrencyRateService currencyRateService;

    public CurrencyRatesController(NbpClient nbpClient, CurrencyRateService currencyRateService) {
        this.nbpClient = nbpClient;
        this.currencyRateService = currencyRateService;
    }

    @GetMapping(value = "rate/{code}/{start}/{end}")
    public ResponseEntity getRate(@PathVariable String code, @PathVariable LocalDate start, @PathVariable LocalDate end) {

        var response = nbpClient.getRates(code, start, end);
        return ResponseEntity.ok(response);
    }
}