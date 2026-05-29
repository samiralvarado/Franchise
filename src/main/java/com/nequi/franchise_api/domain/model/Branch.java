package com.nequi.franchise_api.domain.model;

import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class Branch {

    private String id;
    private String name;
    private List<Product> products;

}
