package com.nequi.franchise_api.domain.model.dto;

import com.nequi.franchise_api.domain.model.Product;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductReport {
    private String branchName;
    private Product product;
}
