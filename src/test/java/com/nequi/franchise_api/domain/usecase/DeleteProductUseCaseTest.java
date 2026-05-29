package com.nequi.franchise_api.domain.usecase;

import static org.mockito.Mockito.*;

import com.nequi.franchise_api.domain.model.Branch;
import com.nequi.franchise_api.domain.model.Product;
import reactor.test.StepVerifier;
import reactor.core.publisher.Mono;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class DeleteProductUseCaseTest {
    @Mock private FranchiseRepository repo;
    @InjectMocks private DeleteProductUseCase useCase;

    @Test
    void shouldDeleteProduct() {
        Product p = Product.builder().id("p1").build();
        Branch b = Branch.builder().id("b1").products(new ArrayList<>(List.of(p))).build();
        Franchise f = Franchise.builder().id("f1").branches(new ArrayList<>(List.of(b))).build();

        when(repo.findById("f1")).thenReturn(Mono.just(f));
        when(repo.save(any())).thenReturn(Mono.just(f));

        StepVerifier.create(useCase.execute("f1", "b1", "p1"))
                .expectNextMatches(fr -> fr.getBranches().get(0).getProducts().isEmpty())
                .verifyComplete();
    }
}
