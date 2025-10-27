package com.crypto.monitor.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@NoArgsConstructor
@Document(collection = "crypto_prices")
public class CryptoPrice {
    @Id
    private String id;
    private String symbol;
    private Double price;
    private Instant timestamp;

    public CryptoPrice(String symbol, Double price, Instant timestamp) {
        this.symbol = symbol;
        this.price = price;
        this.timestamp = timestamp;
    }
}
