package com.example.spring_6_rest_mvc.controller;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.spring_6_rest_mvc.entities.Customer;
import com.example.spring_6_rest_mvc.exception.NotFoundException;
import com.example.spring_6_rest_mvc.repositories.CustomerRepository;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;


@SpringBootTest
class CustomerControllerTestIT {

  @Autowired
  CustomerController customerController;

  @Autowired
  CustomerRepository customerRepository;


  @Test
  void testCustomerNotFound() {
    assertThrows(NotFoundException.class,
        () -> customerController.getCustomerById(UUID.randomUUID()));
  }

  @Rollback
  @Transactional
  @Test
  void testEmptyList() {
    customerRepository.deleteAll();
    List<Customer> customerList = customerRepository.findAll();

    assertThat(customerList.size()).isEqualTo(0);

  }
}