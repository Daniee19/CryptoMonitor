package com.crypto.monitor.backend.repository;

import com.crypto.monitor.backend.model.CryptoPrice;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface CryptoRepository extends ReactiveMongoRepository<CryptoPrice, String> {
    Flux<CryptoPrice> findBySymbol(String symbol);
}
