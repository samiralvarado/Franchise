package com.nequi.franchise_api.infrastructure.adapters.driven.mongo.mapper;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.infrastructure.adapters.driven.mongo.entity.FranchiseEntity;

public class MongoMapper {
    public static Franchise toDomain(FranchiseEntity entity) {
        return Franchise.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

    public static FranchiseEntity toEntity(Franchise domain) {
        return FranchiseEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .build();
    }
}