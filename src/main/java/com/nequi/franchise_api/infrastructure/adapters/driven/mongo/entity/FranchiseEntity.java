package com.nequi.franchise_api.infrastructure.adapters.driven.mongo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Document(collection = "franchises")
public class FranchiseEntity {
    @Id
    private String id;
    private String name;
}