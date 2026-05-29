package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.Branch;
import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class AddBranchUseCase {

    private final FranchiseRepository franchiseRepository;

    public Mono<Franchise> execute(String franchiseId, Branch branch) {
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada con ID: " + franchiseId)))
                .map(franchise -> {
                    if (franchise.getBranches().stream().anyMatch(b -> b.getName().equals(branch.getName()))) {
                        throw new RuntimeException("La sucursal ya existe en esta franquicia");
                    }
                    franchise.getBranches().add(branch);
                    return franchise;
                })
                .flatMap(franchiseRepository::save);
    }
}