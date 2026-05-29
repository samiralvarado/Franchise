package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.dto.ProductReport;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class GetMaxStockUseCase {
    private final FranchiseRepository repository;

    public Flux<ProductReport> execute(String franchiseId) {
        return repository.getMaxStockPerBranch(franchiseId);
    }
}