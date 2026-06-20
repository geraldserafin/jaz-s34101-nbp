package com.example.jaz34101nbp;


import java.time.LocalDate;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class NbpClient {
    private final RestClient client;

    public NbpClient() {
        this.client = RestClient.builder()
            .baseUrl("https://api.nbp.pl/api")
            .defaultHeader(HttpHeaders.ACCEPT, "application/json")
            .build();
    }

    public String getRates(String code, LocalDate start, LocalDate end) {
        var isoStart = LocalDateFormatter.toISO8601(start);
        var isoEnd = LocalDateFormatter.toISO8601(end);

        return this.client.get()
            .uri(
                "exchangerates/rates/{table}/{code}/{start}/{end}", "A", 
                code, isoStart, isoEnd
            )
            .retrieve()
            .body(String.class);
    }
}