package com.example.jaz34101nbp;

import org.springframework.stereotype.Service;

@Service
class CurrencyRateService { 
    public final CurrencyRateRepository currencyRateRepository;

    public CurrencyRateService(CurrencyRateRepository currencyRateRepository) {
        this.currencyRateRepository = currencyRateRepository;
    }

    public CurrencyRate save(CurrencyRate rate) {
       return this.currencyRateRepository.save(rate);
    }
}