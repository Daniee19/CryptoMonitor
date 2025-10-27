package com.crypto.monitor.backend.handler;

import com.crypto.monitor.backend.model.CryptoPrice;
import com.crypto.monitor.backend.service.ICryptoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class CryptoHandler {

    @Autowired
    ICryptoService cryptoService;


    //Obtener todos los precios
    public Mono<ServerResponse> streamPrices(ServerRequest request) {

        String symbol = request.pathVariable("symbol");

        return ServerResponse.ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(cryptoService.streamPrices(symbol), CryptoPrice.class);
    }

}
