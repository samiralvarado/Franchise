package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.Branch;
import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.model.Product;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AddProductUseCaseTest {

    @Mock
    private FranchiseRepository repository;

    @InjectMocks
    private AddProductUseCase useCase;

    @Test
    void shouldAddProductToBranchSuccessfully() {
        Branch branch = Branch.builder().id("b1").products(new ArrayList<>()).build();
        Franchise franchise = Franchise.builder().id("f1").branches(new ArrayList<>(List.of(branch))).build();
        Product newProduct = Product.builder().name("Café").build();

        when(repository.findById("f1")).thenReturn(Mono.just(franchise));
        when(repository.save(any())).thenReturn(Mono.just(franchise));

        StepVerifier.create(useCase.execute("f1", "b1", newProduct))
                .expectNextMatches(f -> f.getBranches().get(0).getProducts().size() == 1)
                .verifyComplete();
    }

    @Test
    void shouldThrowExceptionWhenBranchNotFound() {
        Franchise franchise = Franchise.builder().branches(new ArrayList<>()).build(); // Sin sucursales

        when(repository.findById("f1")).thenReturn(Mono.just(franchise));

        StepVerifier.create(useCase.execute("f1", "non-existent-id", Product.builder().build()))
                .expectErrorMatches(throwable -> throwable.getMessage().contains("Branch not found"))
                .verify();
    }
}
