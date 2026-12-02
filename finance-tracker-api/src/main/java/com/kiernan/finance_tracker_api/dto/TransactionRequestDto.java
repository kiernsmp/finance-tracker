package com.kiernan.finance_tracker_api.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import lombok.Getter;

@Getter
public class TransactionRequestDto {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private LocalDate date;
    private BigDecimal amount;
    private String description;
    private String metaNotes;

    public TransactionRequestDto(LocalDate date, String transaction, String description, String metaNotes) {
        this.date = date;
        this.amount = new BigDecimal(transaction.replace(",", "")).setScale(2, RoundingMode.HALF_UP);
        this.description = description;
        this.metaNotes = metaNotes;
    }

}
