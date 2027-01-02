package com.cadugr.algashop.ordering.domain.valueobject;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AddressTest {

    private final Address address = Address.builder()
            .street("Bourbon Street")
            .number("1134")
            .complement("Apt. 114")
            .neighborhood("North Ville")
            .city("York")
            .state("South California")
            .zipCode(new ZipCode("12345"))
            .build();

    @Test
    void shouldGenerateWithValues() {
        Assertions.assertWith(address,
                a -> assertThat(a.street()).isEqualTo("Bourbon Street"),
                a -> assertThat(a.number()).isEqualTo("1134"),
                a -> assertThat(a.complement()).isEqualTo("Apt. 114"),
                a -> assertThat(a.neighborhood()).isEqualTo("North Ville"),
                a -> assertThat(a.city()).isEqualTo("York"),
                a -> assertThat(a.state()).isEqualTo("South California"),
                a -> assertThat(a.zipCode()).isEqualTo(new ZipCode("12345"))
        );
    }

    @Test
    void shouldGenerateWithoutComplement() {
        Address withoutComplement = address.toBuilder().complement(null).build();
        Assertions.assertThat(withoutComplement.complement()).isNull();
    }

    @Test
    void shouldNotGenerateWithNullZipCode() {
        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> address.toBuilder().zipCode(null).build());
    }

    @Test
    void shouldNotGenerateWithNullRequiredField() {
        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> address.toBuilder().street(null).build());

        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> address.toBuilder().number(null).build());

        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> address.toBuilder().neighborhood(null).build());

        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> address.toBuilder().city(null).build());

        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> address.toBuilder().state(null).build());
    }

    @Test
    void shouldNotGenerateWithBlankRequiredField() {
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> address.toBuilder().street("   ").build());

        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> address.toBuilder().number("   ").build());

        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> address.toBuilder().neighborhood("   ").build());

        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> address.toBuilder().city("   ").build());

        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> address.toBuilder().state("   ").build());
    }
}
