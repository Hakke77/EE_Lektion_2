package com.abdilhakim.EE_Lektion_2.service;

import com.abdilhakim.EE_Lektion_2.model.Duck;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class DefaultDuckService implements DuckService {
    private final WebClient webClient;

    @Autowired
    public DefaultDuckService(WebClient webClient) {
        this.webClient = webClient;
    }


    @Override
    public Mono<Duck> getDuck() {
        return webClient.get().uri(uriBuilder -> uriBuilder.path("/random").build()).retrieve().bodyToMono(Duck.class);
    }
}