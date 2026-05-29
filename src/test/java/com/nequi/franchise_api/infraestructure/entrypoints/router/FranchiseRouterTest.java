package com.nequi.franchise_api.infraestructure.entrypoints.router;

import com.nequi.franchise_api.infrastructure.entrypoints.handler.FranchiseHandler;
import com.nequi.franchise_api.infrastructure.entrypoints.router.FranchiseRouter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FranchiseRouterTest {

    private WebTestClient webTestClient;

    @Mock private FranchiseHandler handler;

    @BeforeEach
    void setUp() {
        FranchiseRouter router = new FranchiseRouter();
        RouterFunction<ServerResponse> route = router.route(handler);

        webTestClient = WebTestClient.bindToRouterFunction(route).build();
    }

    @Test
    void shouldMapCreateFranchiseRoute() {
        when(handler.create(any())).thenReturn(Mono.just(ServerResponse.ok().build().block()));

        webTestClient.post()
                .uri("/franchises")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void shouldMapUpdateProductNameRoute() {
        when(handler.updateProductName(any())).thenReturn(Mono.just(ServerResponse.ok().build().block()));

        webTestClient.put()
                .uri("/franchises/f1/branches/b1/products/p1")
                .bodyValue("Nuevo Nombre")
                .exchange()
                .expectStatus().isOk();
    }
}
