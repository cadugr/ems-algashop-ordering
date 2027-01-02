package com.cadugr.algashop.ordering.domain.valueobject;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class DocumentTest {

    @Test
    void shouldGenerateWithValue() {
        Document document = new Document("255-08-0578");
        Assertions.assertThat(document.value()).isEqualTo("255-08-0578");
    }

    @Test
    void shouldNotGenerateWithNull() {
        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> new Document(null));
    }

    @Test
    void shouldNotGenerateWithBlank() {
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Document(""))
                .withMessage("Document cannot be blank");

        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Document("   "))
                .withMessage("Document cannot be blank");
    }

    @Test
    void shouldReturnValueAsString() {
        Assertions.assertThat(new Document("255-08-0578")).hasToString("255-08-0578");
    }
}
