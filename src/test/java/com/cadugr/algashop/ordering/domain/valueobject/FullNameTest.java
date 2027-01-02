package com.cadugr.algashop.ordering.domain.valueobject;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class FullNameTest {

    @Test
    void shouldGenerateWithTrimmedValues() {
        FullName fullName = new FullName(" John ", " Doe ");
        Assertions.assertThat(fullName.firstName()).isEqualTo("John");
        Assertions.assertThat(fullName.lastName()).isEqualTo("Doe");
    }

    @Test
    void shouldNotGenerateWithBlank() {
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new FullName("   ", "Doe"))
                .withMessage("FullName cannot be blank");

        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new FullName("John", "   "))
                .withMessage("FullName cannot be blank");
    }

    @Test
    void shouldReturnValueAsString() {
        Assertions.assertThat(new FullName("John", "Doe")).hasToString("John Doe");
    }
}
