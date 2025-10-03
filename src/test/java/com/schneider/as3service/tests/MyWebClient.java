package com.schneider.as3service.tests;

import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

public class MyWebClient {

    private final WebClient webClient;

    public MyWebClient(String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public Mono<String> getExampleDataReactive() {
        return webClient.get()
                .uri("/data")
                .retrieve()
                .bodyToMono(String.class);
    }

    public <T> Mono<T> postExampleDataReactive(Object requestBody, Class<T> responseType) {
        return webClient.post()
                .uri("/data")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(responseType);
    }
}