package io.github.frankleyrocha.pocs.pagination_poc.infra.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.lang.NonNull;

@ConfigurationProperties(prefix = "reqres")
public record ReqResProperties(
                @NonNull String baseUrl,
                @NonNull String privateKey) {
}