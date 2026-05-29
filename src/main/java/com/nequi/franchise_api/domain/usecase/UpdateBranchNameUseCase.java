package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UpdateBranchNameUseCase {

    private final FranchiseRepository franchiseRepository;

    public Mono<Franchise> updateBranchName(String fId, String bId, String newName) {

        return franchiseRepository.findById(fId)
                .flatMap(franchise -> {
                    franchise.getBranches().stream()
                            .filter(b -> b.getId().equals(bId))
                            .findFirst()
                            .ifPresent(b -> b.setName(newName));

                    return franchiseRepository.save(franchise);
                });
    }
}
