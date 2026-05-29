package com.nequi.franchise_api.domain.usecase;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.nequi.franchise_api.domain.model.Franchise;
import com.nequi.franchise_api.domain.spi.FranchiseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.test.StepVerifier;
import reactor.core.publisher.Mono;


@ExtendWith(MockitoExtension.class)
class CreateFranchiseUseCaseTest {
    @Mock
    private FranchiseRepository repo;
    @InjectMocks
    private CreateFranchiseUseCase useCase;

    @Test
    void shouldCreateFranchise() {
        Franchise f = Franchise.builder().name("Nequi Test").build();
        when(repo.findByName(f.getName())).thenReturn(Mono.empty());
        when(repo.save(any())).thenReturn(Mono.just(f));

        StepVerifier.create(useCase.execute(f))
                .expectNextCount(1)
                .verifyComplete();
    }
}
