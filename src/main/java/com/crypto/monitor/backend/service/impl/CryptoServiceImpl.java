package com.crypto.monitor.backend.service.impl;

import com.crypto.monitor.backend.model.CryptoPrice;
import com.crypto.monitor.backend.repository.CryptoRepository;
import com.crypto.monitor.backend.service.ICryptoService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.Instant;

@Service
public class CryptoServiceImpl implements ICryptoService {

    private final WebClient webClient = WebClient.create("https://api.coingecko.com/api/v3");

    @Autowired
    private CryptoRepository cryptoRepository;

    @Override
    public Flux<CryptoPrice> streamPrices(String symbol) {
        return Flux.interval(Duration.ofSeconds(5)) //Cada 5 segundos va a hacer una petición
                .flatMap(tick -> webClient.get().uri("/simple/price?ids=" + symbol + "&vs_currencies=usd")
                        .retrieve() //Se convierte a JsonNode para acceder a sus datos de manera más rápida
                        .bodyToMono(JsonNode.class).map(json ->
                                new CryptoPrice(
                                        symbol.toUpperCase(),
                                        json.get(symbol).get("usd").asDouble(),
                                        Instant.now()))
                        .flatMap(cryptoRepository::save) //guardar automáticamente en Mongo de forma no bloqueante
                        //Mongo autogenera el id por cada documento insertado
                        .onErrorResume(e -> Mono.empty()) //En caso de error, no rompe el flujo
                );
    }

}
