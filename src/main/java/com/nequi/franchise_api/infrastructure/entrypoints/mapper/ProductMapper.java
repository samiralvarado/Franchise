package com.nequi.franchise_api.infrastructure.entrypoints.mapper;

import com.nequi.franchise_api.domain.model.Product;
import com.nequi.franchise_api.infrastructure.entrypoints.dto.ProductRequest;

public class ProductMapper {

    public static Product toDomain(ProductRequest request) {
        return Product.builder()
                .name(request.getName())
                .stock(request.getStock())
                .build();
    }

}
