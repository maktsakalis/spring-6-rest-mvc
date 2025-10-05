package com.example.spring_6_rest_mvc.bootstrap;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.spring_6_rest_mvc.repositories.BeerRepository;
import com.example.spring_6_rest_mvc.repositories.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class DataInitializerTest {

  @Autowired
  BeerRepository beerRepository;

  @Autowired
  CustomerRepository customerRepository;

  DataInitializer dataInitializer;

  @BeforeEach
  void setUp(){
    dataInitializer = new DataInitializer(customerRepository, beerRepository);
  }

  @Test
  void run() {

    dataInitializer.run();

    assertThat(beerRepository.count()).isEqualTo(3);
    assertThat(customerRepository.count()).isEqualTo(3);

  }
}