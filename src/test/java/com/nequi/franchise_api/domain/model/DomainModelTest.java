package com.nequi.franchise_api.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class DomainModelTest {

    @Test
    @DisplayName("Debería crear una Franquicia con sus valores por defecto")
    void shouldCreateFranchiseCorrectly() {
        Franchise franchise = Franchise.builder()
                .id("1")
                .name("Nequi Coffee")
                .build();

        assertThat(franchise.getId()).isEqualTo("1");
        assertThat(franchise.getName()).isEqualTo("Nequi Coffee");
        assertThat(franchise.getBranches()).isEmpty(); // Prueba el @Builder.Default
    }

    @Test
    @DisplayName("Debería agregar sucursales a una franquicia")
    void shouldAddBranchToFranchise() {
        Branch branch = Branch.builder().id("b1").name("Sucursal Norte").build();
        Franchise franchise = Franchise.builder()
                .branches(new ArrayList<>(List.of(branch)))
                .build();

        assertThat(franchise.getBranches()).hasSize(1);
        assertThat(franchise.getBranches().get(0).getName()).isEqualTo("Sucursal Norte");
    }

    @Test
    @DisplayName("Debería probar la inmutabilidad relativa del Builder toBuilder en Product")
    void shouldUseToBuilderInProduct() {
        Product original = Product.builder().id("p1").name("Café").stock(10).build();

        Product modified = original.toBuilder().stock(20).build();

        assertThat(modified.getId()).isEqualTo("p1");
        assertThat(modified.getStock()).isEqualTo(20);
    }
}