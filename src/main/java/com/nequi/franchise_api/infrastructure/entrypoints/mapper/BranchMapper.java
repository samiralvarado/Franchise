package com.nequi.franchise_api.infrastructure.entrypoints.mapper;

import com.nequi.franchise_api.domain.model.Branch;
import com.nequi.franchise_api.infrastructure.entrypoints.dto.BranchRequest;
import java.util.ArrayList;

public class BranchMapper {
    public static Branch toDomain(BranchRequest request) {
        return Branch.builder()
                .name(request.getName())
                .products(new ArrayList<>())
                .build();
    }
}
