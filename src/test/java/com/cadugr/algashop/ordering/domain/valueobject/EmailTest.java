package com.cadugr.algashop.ordering.domain.valueobject;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class EmailTest {

    @Test
    void shouldGenerateWithValue() {
        Email email = new Email("john.doe@gmail.com");
        Assertions.assertThat(email.value()).isEqualTo("john.doe@gmail.com");
    }

    @Test
    void shouldNotGenerateWithNull() {
        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> new Email(null));
    }

    @Test
    void shouldNotGenerateWithBlank() {
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Email("   "))
                .withMessage("Email is invalid");
    }

    @Test
    void shouldNotGenerateWithInvalidFormat() {
        for (String invalid : List.of("invalid", "john.doe@", "@gmail.com", "john doe@gmail.com")) {
            Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                    .as(invalid)
                    .isThrownBy(() -> new Email(invalid))
                    .withMessage("Email is invalid");
        }
    }

    @Test
    void shouldReturnValueAsString() {
        Assertions.assertThat(new Email("john.doe@gmail.com")).hasToString("john.doe@gmail.com");
    }
}
