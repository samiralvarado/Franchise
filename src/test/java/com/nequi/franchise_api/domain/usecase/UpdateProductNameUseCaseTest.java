package com.nequi.franchise_api.domain.usecase;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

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
class UpdateProductNameUseCaseTest {
    @Mock private FranchiseRepository repo;
    @InjectMocks private UpdateProductNameUseCase useCase;

    @Test
    void shouldUpdateProductName() {
        Product p = Product.builder().id("p1").name("Viejo").build();
        Branch b = Branch.builder().id("b1").products(new ArrayList<>(List.of(p))).build();
        Franchise f = Franchise.builder().branches(new ArrayList<>(List.of(b))).build();

        when(repo.findById("f1")).thenReturn(Mono.just(f));
        when(repo.save(any())).thenReturn(Mono.just(f));

        StepVerifier.create(useCase.updateProductName("f1", "b1", "p1", "Nuevo"))
                .expectNextMatches(fr -> fr.getBranches().get(0).getProducts().get(0).getName().equals("Nuevo"))
                .verifyComplete();
    }
}
