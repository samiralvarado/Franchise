package com.nequi.franchise_api.domain.usecase;

import com.nequi.franchise_api.domain.model.Branch;
import com.nequi.franchise_api.domain.model.Franchise;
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
class AddBranchUseCaseTest {

    @Mock
    private FranchiseRepository repository;

    @InjectMocks
    private AddBranchUseCase useCase;

    @Test
    void shouldAddBranchSuccessfully() {
        Franchise franchise = Franchise.builder().id("1").branches(new ArrayList<>()).build();
        Branch newBranch = Branch.builder().name("Norte").build();

        when(repository.findById("1")).thenReturn(Mono.just(franchise));
        when(repository.save(any())).thenReturn(Mono.just(franchise));

        StepVerifier.create(useCase.execute("1", newBranch))
                .expectNextMatches(f -> f.getBranches().size() == 1)
                .verifyComplete();
    }

    @Test
    void shouldThrowExceptionWhenBranchNameExists() {
        Branch existing = Branch.builder().name("Norte").build();
        Franchise franchise = Franchise.builder().branches(new ArrayList<>(List.of(existing))).build();

        when(repository.findById("1")).thenReturn(Mono.just(franchise));

        StepVerifier.create(useCase.execute("1", existing))
                .expectErrorMatches(throwable -> throwable.getMessage().contains("ya existe"))
                .verify();
    }
}
