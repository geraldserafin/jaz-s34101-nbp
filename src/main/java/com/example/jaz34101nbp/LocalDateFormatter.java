package com.example.jaz34101nbp;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class LocalDateFormatter {

    public static String toISO8601(LocalDate date) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ssX");
        return date.atStartOfDay().atOffset(ZoneOffset.UTC).format(dtf);
    }
    
}