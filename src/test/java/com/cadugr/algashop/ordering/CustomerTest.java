package com.cadugr.algashop.ordering;

import com.cadugr.algashop.ordering.domain.entity.Customer;
import org.junit.jupiter.api.Test;

import java.util.UUID;

public class CustomerTest {

    @Test
    public void TestingCustomer() {
        Customer customer = new Customer(); //Problema: instanciar um Customer sem dados não é correto.
        customer.setId(UUID.randomUUID()); //Problema: todas as propriedades são mutáveis. Ex: faz sentido alterar o identificador do Customer?
        customer.setFullName("John Doe");
        customer.setDocument("1234");
        customer.setLoyaltyPoints(10);
    }
}
