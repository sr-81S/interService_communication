package com.ecom.consumer.httpinterface;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.client.support.RestTemplateAdapter;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.util.DefaultUriBuilderFactory;

@Configuration
public class HttpInterfaceConfig {

    //for WebClient
    @Bean
    @LoadBalanced
    public WebClient.Builder loadWebClientBuilder(){
       return WebClient.builder();
    }

    @Bean
    public ProviderHttpInterface httpInterface(@Qualifier("loadWebClientBuilder") WebClient.Builder webClientBuilder) {
        WebClient webClient = webClientBuilder
                .baseUrl("http://provider-service")
                .build();
        WebClientAdapter adapter = WebClientAdapter.create(webClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        ProviderHttpInterface service = factory.createClient(ProviderHttpInterface.class);
        return service;
    }

    //for RestClient with load balaence
//    @Bean
//    @LoadBalanced
//    public RestClient.Builder loadRestClientBuilder() {
//        return RestClient.builder();
//    }
//
//    @Bean
//    public ProviderHttpInterface httpInterface(@Qualifier("loadRestClientBuilder") RestClient.Builder restClientBuilder) {
//        RestClient restClient = restClientBuilder
//            .baseUrl("http://provider-service")
//            .build();
//        RestClientAdapter adapter = RestClientAdapter.create(restClient);
//        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
//        ProviderHttpInterface service = factory.createClient(ProviderHttpInterface.class);
//        return service;
//    }

    //for Rest Template with load balanece

//    @Bean
//    @LoadBalanced
//    public RestTemplate restTemplateWithLoadBalanced(RestTemplateBuilder builder ) {
//        return new RestTemplate();
//    }
//
//    @Bean
//    public ProviderHttpInterface httpInterface(@Qualifier("restTemplateWithLoadBalanced")RestTemplate restTemplate) {
//        restTemplate.setUriTemplateHandler(new DefaultUriBuilderFactory("http://provider-service"));
//        RestTemplateAdapter adapter = RestTemplateAdapter.create(restTemplate);
//        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
//        ProviderHttpInterface service = factory.createClient(ProviderHttpInterface.class);
//        return service;
//    }
}
