package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.ArrayList;

@RequiredArgsConstructor
public class CreateFranchiseUseCase {

    private final FranchiseRepository franchiseRepository;

    public Mono<Franchise> execute(Franchise franchise) {
        return Mono.just(franchise)
                .filter(f -> f.getName() != null && !f.getName().trim().isEmpty())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("El nombre de la franquicia es obligatorio")))

                .filter(f -> f.getName().length() >= 3)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("El nombre debe tener al menos 3 caracteres")))

                    .flatMap(f -> franchiseRepository.findByName(f.getName())
                        .flatMap(existing -> Mono.<Franchise>error(new RuntimeException("Ya existe una franquicia con ese nombre")))
                        .defaultIfEmpty(f))

                .map(f -> {
                    if (f.getBranches() == null) {
                        f.setBranches(new ArrayList<>());
                    }
                    return f;
                })

                .flatMap(franchiseRepository::save);
    }
}
