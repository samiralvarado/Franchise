package com.nequi.franchise_api.domain.spi;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.model.dto.ProductReport;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface FranchiseRepository {

    Mono<Franchise> save(Franchise franchise);
    Mono<Franchise> findById(String id);
    Flux<ProductReport> getMaxStockPerBranch(String franchiseId);
    Mono<Franchise> findByName(String name);

}