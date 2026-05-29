package com.nequi.franchise_api.infrastructure.config;

import com.nequi.franchise_api.domain.usecase.*;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateFranchiseUseCase createFranchiseUseCase(FranchiseRepository franchiseRepository) {
        return new CreateFranchiseUseCase(franchiseRepository);
    }

    @Bean
    public AddBranchUseCase addBranchUseCase(FranchiseRepository franchiseRepository) {
        return new AddBranchUseCase(franchiseRepository);
    }

    @Bean
    public AddProductUseCase addProductUseCase(FranchiseRepository franchiseRepository) {
        return new AddProductUseCase(franchiseRepository);
    }

    @Bean
    public DeleteProductUseCase deleteProductUseCase(FranchiseRepository franchiseRepository) {
        return new DeleteProductUseCase(franchiseRepository);
    }

    @Bean
    public UpdateStockUseCase updateStockUseCase(FranchiseRepository franchiseRepository) {
        return new UpdateStockUseCase(franchiseRepository);
    }

    @Bean
    public GetMaxStockUseCase getMaxStockUseCase(FranchiseRepository franchiseRepository) {
        return new GetMaxStockUseCase(franchiseRepository);
    }

}