package com.nequi.franchise_api.infrastructure.entrypoints.mapper;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.infrastructure.entrypoints.dto.FranchiseRequest;

public class FranchiseMapper {
    public static Franchise toDomain(FranchiseRequest request) {
        return Franchise.builder()
                .name(request.getName())
                .build();
    }
}
