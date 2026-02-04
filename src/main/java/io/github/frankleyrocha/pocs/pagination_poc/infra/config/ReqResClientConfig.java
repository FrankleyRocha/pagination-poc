package io.github.frankleyrocha.pocs.pagination_poc.infra.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import io.github.frankleyrocha.pocs.pagination_poc.client.reqres.ReqResClient;

@Configuration
@EnableConfigurationProperties(ReqResProperties.class)
public class ReqResClientConfig {

        private static final String API_KEY_HEADER = "X-API-KEY";

        @Bean
        ReqResClient reqResClient(ReqResProperties props) {

                RestClient restClient = RestClient.builder()
                                .baseUrl(props.baseUrl())
                                .defaultHeader(API_KEY_HEADER, props.privateKey())
                                .build();

                return HttpServiceProxyFactory
                                .builderFor(RestClientAdapter.create(restClient))
                                .build()
                                .createClient(ReqResClient.class);
        }
}
