package com.cadugr.algashop.ordering.domain.valueobject;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class ZipCodeTest {

    @Test
    void shouldGenerateWithValue() {
        ZipCode zipCode = new ZipCode("12345");
        Assertions.assertThat(zipCode.value()).isEqualTo("12345");
    }

    @Test
    void shouldNotGenerateWithNull() {
        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> new ZipCode(null));
    }

    @Test
    void shouldNotGenerateWithBlank() {
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new ZipCode("     "));
    }

    @Test
    void shouldNotGenerateWithInvalidLength() {
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new ZipCode("1234"));

        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new ZipCode("123456"));
    }

    @Test
    void shouldReturnValueAsString() {
        Assertions.assertThat(new ZipCode("12345")).hasToString("12345");
    }
}
