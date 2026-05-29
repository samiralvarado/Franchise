package com.nequi.franchise_api.infraestructure.entrypoints.handler;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.usecase.*;
import com.nequi.franchise_api.infrastructure.entrypoints.dto.FranchiseRequest;
import com.nequi.franchise_api.infrastructure.entrypoints.handler.FranchiseHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.server.RouterFunctions;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FranchiseHandlerTest {

    private WebTestClient webTestClient;

    @Mock private CreateFranchiseUseCase createUseCase;
    // Debes mockear TODOS los casos de uso inyectados en el handler
    @Mock private AddBranchUseCase addBranchUseCase;
    @Mock private AddProductUseCase addProductUseCase;
    @Mock private DeleteProductUseCase deleteProductUseCase;
    @Mock private UpdateStockUseCase updateStockUseCase;
    @Mock private GetMaxStockUseCase getMaxStockUseCase;
    @Mock private UpdateFranchiseUseCase updateFranchiseUseCase;
    @Mock private UpdateProductNameUseCase updateProductNameUseCase;
    @Mock private UpdateBranchNameUseCase updateBranchNameUseCase;

    @BeforeEach
    void setUp() {
        FranchiseHandler handler = new FranchiseHandler(
                createUseCase, addBranchUseCase, addProductUseCase, deleteProductUseCase,
                updateStockUseCase, getMaxStockUseCase, updateFranchiseUseCase,
                updateProductNameUseCase, updateBranchNameUseCase
        );

        webTestClient = WebTestClient.bindToRouterFunction(
                RouterFunctions.route().POST("/franchises", handler::create).build()
        ).build();
    }

    @Test
    void shouldCreateFranchiseSuccessfully() {
        Franchise mockFranchise = Franchise.builder().id("1").name("Nequi").build();
        when(createUseCase.execute(any())).thenReturn(Mono.just(mockFranchise));

        webTestClient.post()
                .uri("/franchises")
                .bodyValue(FranchiseRequest.builder().name("Nequi").build())
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.name").isEqualTo("Nequi");
    }
}
