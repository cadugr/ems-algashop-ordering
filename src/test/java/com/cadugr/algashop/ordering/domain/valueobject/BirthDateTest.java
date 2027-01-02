package com.cadugr.algashop.ordering.domain.valueobject;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class BirthDateTest {

    @Test
    void shouldGenerateWithValue() {
        BirthDate birthDate = new BirthDate(LocalDate.of(1991, 7, 5));
        Assertions.assertThat(birthDate.value()).isEqualTo(LocalDate.of(1991, 7, 5));
    }

    @Test
    void shouldGenerateWithCurrentDate() {
        BirthDate birthDate = new BirthDate(LocalDate.now());
        Assertions.assertThat(birthDate.age()).isZero();
    }

    @Test
    void shouldNotGenerateWithNull() {
        Assertions.assertThatNullPointerException()
                .isThrownBy(() -> new BirthDate(null));
    }

    @Test
    void shouldNotGenerateWithFutureDate() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        Assertions.assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BirthDate(tomorrow))
                .withMessage("BirthDate must be a past date");
    }

    @Test
    void shouldCalculateAge() {
        BirthDate birthdayToday = new BirthDate(LocalDate.now().minusYears(30));
        BirthDate birthdayTomorrow = new BirthDate(LocalDate.now().minusYears(30).plusDays(1));

        Assertions.assertThat(birthdayToday.age()).isEqualTo(30);
        Assertions.assertThat(birthdayTomorrow.age()).isEqualTo(29);
    }

    @Test
    void shouldReturnValueAsString() {
        Assertions.assertThat(new BirthDate(LocalDate.of(1991, 7, 5))).hasToString("1991-07-05");
    }
}
