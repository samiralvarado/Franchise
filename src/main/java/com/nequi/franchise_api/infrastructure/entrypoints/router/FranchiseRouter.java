package com.nequi.franchise_api.infrastructure.entrypoints.router;

import com.nequi.franchise_api.infrastructure.entrypoints.handler.FranchiseHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class FranchiseRouter {

    @Bean
    @RouterOperations({
            @RouterOperation(path = "/franchises", operation = @Operation(summary = "Crear franquicia")),
            @RouterOperation(path = "/franchises/{id}/branches", operation = @Operation(
                    parameters = {@Parameter(in = ParameterIn.PATH, name = "id", description = "ID de la franquicia")})),
            @RouterOperation(path = "/franchises/{franchiseId}/branches/{branchId}/products", operation = @Operation(
                    parameters = {
                            @Parameter(in = ParameterIn.PATH, name = "franchiseId", description = "ID de la franquicia"),
                            @Parameter(in = ParameterIn.PATH, name = "branchId", description = "ID de la sucursal")
                    })),
            @RouterOperation(path = "/franchises/{franchiseId}/branches/{branchId}/products/{productId}/stock", operation = @Operation(
                    parameters = {
                            @Parameter(in = ParameterIn.PATH, name = "franchiseId"),
                            @Parameter(in = ParameterIn.PATH, name = "branchId"),
                            @Parameter(in = ParameterIn.PATH, name = "productId")
                    }))
    })
    public RouterFunction<ServerResponse> route(FranchiseHandler handler) {
        return RouterFunctions.route()
                .POST("/franchises", handler::create)
                .POST("/franchises/{id}/branches", handler::addBranch)
                .POST("/franchises/{franchiseId}/branches/{branchId}/products", handler::addProduct)
                .DELETE("/franchises/{franchiseId}/branches/{branchId}/products/{productId}", handler::deleteProduct)
                .PATCH("/franchises/{franchiseId}/branches/{branchId}/products/{productId}/stock", handler::updateStock)
                .GET("/franchises/{id}/max-stock", handler::getMaxStockProducts)
                .PUT("/franchises/{id}", handler::updateFranchiseName)
                .PUT("/franchises/{franchiseId}/branches/{branchId}", handler::updateBranchName)
                .PUT("/franchises/{franchiseId}/branches/{branchId}/products/{productId}", handler::updateProductName)
                .build();
    }
}