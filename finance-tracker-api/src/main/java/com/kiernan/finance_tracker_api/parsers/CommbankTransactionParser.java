package com.kiernan.finance_tracker_api.parsers;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.web.multipart.MultipartFile;
import com.kiernan.finance_tracker_api.dto.TransactionRequestDto;

public class CommbankTransactionParser implements TransactionParser {
    
    @Override
    public List<TransactionRequestDto> parse(MultipartFile file) {

    List<TransactionRequestDto> records = new ArrayList<>();

        try (Reader reader = new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8);
            CSVParser parser = CSVFormat.DEFAULT.parse(reader)) {

                boolean isHeader = true;

                for (CSVRecord record : parser) {

                    if (isHeader) {
                        isHeader = false;
                        continue;
                    }
                    String[] tokens = record.get(1).split("(?=##)", 2);

                    records.add(new TransactionRequestDto(
                            LocalDate.parse(
                                    record.get(0).substring(0, 10),
                                    DateTimeFormatter.ofPattern("dd/MM/uuuu")),
                            record.get(2),
                            tokens[0].trim(),
                            tokens.length > 1 ? tokens[1].trim() : ""));
                }

                return records;

            } catch (IOException e) {
                throw new RuntimeException("Failed to parse CSV", e);
            }

    }
}
