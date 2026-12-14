package com.ecom.consumer.transastionService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class AccountsClientConfig {

    @Bean
    public AccountsClient accountsClient() {
        WebClient webClient = WebClient.builder()
                .baseUrl("http://localhost:8081")
                .build();
        WebClientAdapter webClientAdapter = WebClientAdapter.create(webClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(webClientAdapter).build();
        AccountsClient service = factory.createClient(AccountsClient.class);
        return service;
    }
}
