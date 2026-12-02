package com.abhishek.module12.api_gateway.filters;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

// GLOBAL FILTER

@Component
@Slf4j
public class GlobalLoggingFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // Pre filter
        log.info("Logging from Global pre: {}", exchange.getRequest().getURI());

        // Post filter
        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            log.info("Logging from Global post: {}", exchange.getResponse().getStatusCode());
        }));
    }

    // Filter order (-infi to +infi)
    @Override
    public int getOrder() {
        return 5;
    }
}
