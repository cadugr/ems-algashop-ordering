package com.cadugr.algashop.ordering.domain.valueobject;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class PhoneTest {

    @Test
    void shouldGenerateWithValue() {
        Phone phone = new Phone("478-256-2504");
        Assertions.assertThat(phone.value()).isEqualTo("478-256-2504");
    }

    @Test
    void shouldNotGenerateWithNull() {
        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> new Phone(null));
    }

    @Test
    void shouldNotGenerateWithBlank() {
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Phone(""))
                .withMessage("Phone cannot be blank");

        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Phone("   "))
                .withMessage("Phone cannot be blank");
    }

    @Test
    void shouldReturnValueAsString() {
        Assertions.assertThat(new Phone("478-256-2504")).hasToString("478-256-2504");
    }
}
