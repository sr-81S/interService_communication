package com.ecom.consumer.webclient;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    //add load balancing to the webclient

    @Bean
    @LoadBalanced
    public WebClient.Builder loadbalancedWebClientBuilder(){
        return WebClient.builder();
    }

    @Bean
    public WebClient webClient(@Qualifier("loadbalancedWebClientBuilder") WebClient.Builder builder) {

        return builder.baseUrl("http://provider-service").build();
    }
}
