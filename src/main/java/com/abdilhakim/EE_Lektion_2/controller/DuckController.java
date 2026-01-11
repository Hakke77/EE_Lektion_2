package com.abdilhakim.EE_Lektion_2.controller;


import com.abdilhakim.EE_Lektion_2.model.Duck;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import com.abdilhakim.EE_Lektion_2.service.DefaultDuckService;
import com.abdilhakim.EE_Lektion_2.service.DuckService;

@RestController
public class DuckController {

    private final DefaultDuckService duckService;

    @Autowired
    public DuckController(DuckService duckService) {
        this.duckService = (DefaultDuckService) duckService;
    }

    @GetMapping
    public Mono<ResponseEntity<Duck>> getDuck() {
        return duckService.getDuck()
                .map(ResponseEntity::ok)
                .onErrorResume(error -> Mono.just(ResponseEntity.badRequest()
                        .build()));
    }
}
