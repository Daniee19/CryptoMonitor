package com.crypto.monitor.backend.router;

import com.crypto.monitor.backend.handler.CryptoHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class CryptoRouter {

    @Bean
    public RouterFunction<ServerResponse> route(CryptoHandler cryptoHandler) {
        return RouterFunctions
                .route(RequestPredicates.GET("/api/prices/{symbol}"), cryptoHandler::streamPrices);
    }

}
