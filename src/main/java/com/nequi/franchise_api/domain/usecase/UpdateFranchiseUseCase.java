package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import com.nequi.franchise_api.infrastructure.adapters.driven.mongo.entity.FranchiseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class UpdateFranchiseUseCase {

    private final FranchiseRepository franchiseRepository;

    public Mono<Franchise> execute(String id, String newName) {
        return franchiseRepository.findById(id)
                .flatMap(f -> {
                    f.setName(newName);
                    return franchiseRepository.save(f);
                });
    }
}
