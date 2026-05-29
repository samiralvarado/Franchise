package com.nequi.franchise_api.infrastructure.entrypoints.handler;


import com.nequi.franchise_api.domain.model.dto.ProductReport;
import com.nequi.franchise_api.domain.usecase.*;
import com.nequi.franchise_api.infrastructure.entrypoints.dto.BranchRequest;
import com.nequi.franchise_api.infrastructure.entrypoints.dto.FranchiseRequest;
import com.nequi.franchise_api.infrastructure.entrypoints.dto.ProductRequest;
import com.nequi.franchise_api.infrastructure.entrypoints.mapper.BranchMapper;
import com.nequi.franchise_api.infrastructure.entrypoints.mapper.FranchiseMapper;
import com.nequi.franchise_api.infrastructure.entrypoints.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class FranchiseHandler {

    private final CreateFranchiseUseCase createFranchiseUseCase;
    private final AddBranchUseCase addBranchUseCase;
    private final AddProductUseCase addProductUseCase;
    private final DeleteProductUseCase deleteProductUseCase;
    private final UpdateStockUseCase updateStockUseCase;
    private final GetMaxStockUseCase getMaxStockUseCase;
    private final UpdateFranchiseUseCase updateFranchiseUseCase;
    private final UpdateProductNameUseCase updateProductNameUseCase;
    private final UpdateBranchNameUseCase updateBranchNameUseCase;


    public Mono<ServerResponse> create(ServerRequest request) {
        return request.bodyToMono(FranchiseRequest.class)
                .flatMap(dto -> {
                    return createFranchiseUseCase.execute(FranchiseMapper.toDomain(dto));
                })
                .flatMap(franchise -> ServerResponse.status(201).bodyValue(franchise))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> addBranch(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(BranchRequest.class)
                .map(BranchMapper::toDomain)
                .flatMap(branch -> addBranchUseCase.execute(id, branch))
                .flatMap(franchise -> ServerResponse.ok().bodyValue(franchise))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> addProduct(ServerRequest request) {
        String franchiseId = request.pathVariable("franchiseId");
        String branchId = request.pathVariable("branchId");

        return request.bodyToMono(ProductRequest.class)
                .map(ProductMapper::toDomain)
                .flatMap(product -> addProductUseCase.execute(franchiseId, branchId, product))
                .flatMap(franchise -> ServerResponse.ok().bodyValue(franchise))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }


    public Mono<ServerResponse> deleteProduct(ServerRequest request) {
        String franchiseId = request.pathVariable("franchiseId");
        String branchId = request.pathVariable("branchId");
        String productId = request.pathVariable("productId");

        return deleteProductUseCase.execute(franchiseId, branchId, productId)
                .flatMap(franchise -> ServerResponse.ok().build())
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> updateStock(ServerRequest request) {
        String franchiseId = request.pathVariable("franchiseId");
        String branchId = request.pathVariable("branchId");
        String productId = request.pathVariable("productId");

        return request.bodyToMono(Integer.class)
                .flatMap(newStock -> updateStockUseCase.updateStock(franchiseId, branchId, productId, newStock))
                .flatMap(franchise -> ServerResponse.ok().bodyValue(franchise))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> getMaxStockProducts(ServerRequest request) {
        String id = request.pathVariable("id");

        return ServerResponse.ok()
                .body(getMaxStockUseCase.execute(id), ProductReport.class)
                .onErrorResume(e -> ServerResponse.notFound().build());
    }

    public Mono<ServerResponse> updateFranchiseName(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(String.class)
                .flatMap(newName -> updateFranchiseUseCase.execute(id, newName))
                .flatMap(f -> ServerResponse.ok().bodyValue(f))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> updateBranchName(ServerRequest request) {
        String fId = request.pathVariable("franchiseId");
        String bId = request.pathVariable("branchId");
        return request.bodyToMono(String.class)
                .flatMap(newName -> updateBranchNameUseCase.updateBranchName(fId, bId, newName))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }

    public Mono<ServerResponse> updateProductName(ServerRequest request) {
        String fId = request.pathVariable("franchiseId");
        String bId = request.pathVariable("branchId");
        String pId = request.pathVariable("productId");
        return request.bodyToMono(String.class)
                .flatMap(newName -> updateProductNameUseCase.updateProductName(fId, bId, pId, newName))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }
}