package com.crypto.monitor.backend.service;

import com.crypto.monitor.backend.model.CryptoPrice;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;


public interface ICryptoService {

    public Flux<CryptoPrice> streamPrices(String symbol);

}
