package com.abdilhakim.EE_Lektion_2.service;

import com.abdilhakim.EE_Lektion_2.model.Duck;
import reactor.core.publisher.Mono;

public interface DuckService {
    Mono<Duck> getDuck();
}
