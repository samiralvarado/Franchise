package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UpdateProductNameUseCase {

    private final FranchiseRepository franchiseRepository;

    public Mono<Franchise> updateProductName(String fId, String bId, String pId, String newName) {
        return franchiseRepository.findById(fId)
                .flatMap(franchise -> {
                    franchise.getBranches().stream()
                            .filter(b -> b.getId().equals(bId))
                            .findFirst()
                            .ifPresent(branch -> {
                                branch.getProducts().stream()
                                        .filter(p -> p.getId().equals(pId))
                                        .findFirst()
                                        .ifPresent(p -> p.setName(newName));
                            });

                    return franchiseRepository.save(franchise);
                });
    }
}
