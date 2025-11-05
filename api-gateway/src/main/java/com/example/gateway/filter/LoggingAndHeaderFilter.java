package com.example.gateway.filter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.time.Instant;
import java.util.UUID;
@Component
public class LoggingAndHeaderFilter implements GlobalFilter, Ordered {
  private static final Logger log = LoggerFactory.getLogger(LoggingAndHeaderFilter.class);
  @Override
  public Mono<Void> filter(ServerWebExchange exchange, org.springframework.cloud.gateway.filter.GatewayFilterChain chain) {
    String requestId = UUID.randomUUID().toString();
    String path = exchange.getRequest().getURI().getPath();
    log.info("[Gateway] {} | path={} | ts={}", requestId, path, Instant.now());
    ServerHttpRequest mutated = exchange.getRequest().mutate()
      .header("X-Gateway-Request-Id", requestId)
      .header("X-Request-Source", "api-gateway")
      .build();
    return chain.filter(exchange.mutate().request(mutated).build())
      .then(Mono.fromRunnable(() -> {
        exchange.getResponse().getHeaders().add("X-Gateway-Processed", "true");
      }));
  }
  @Override
  public int getOrder() {
    return -1;
  }
}