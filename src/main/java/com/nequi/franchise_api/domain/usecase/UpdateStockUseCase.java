package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UpdateStockUseCase {
    private final FranchiseRepository repository;

    public Mono<Franchise> updateStock(String franchiseId, String branchId, String productId, Integer newStock) {
        return repository.findById(franchiseId)
                .map(franchise -> {
                    franchise.getBranches().stream()
                            .filter(b -> b.getId().equals(branchId))
                            .flatMap(b -> b.getProducts().stream())
                            .filter(p -> p.getId().equals(productId))
                            .findFirst()
                            .ifPresentOrElse(p -> p.setStock(newStock),
                                    () -> { throw new RuntimeException("Producto no encontrado"); });
                    return franchise;
                })
                .flatMap(repository::save);
    }
}