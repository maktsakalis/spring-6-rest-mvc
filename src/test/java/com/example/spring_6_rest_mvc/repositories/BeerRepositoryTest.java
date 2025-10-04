package com.example.spring_6_rest_mvc.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.spring_6_rest_mvc.entities.Beer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class BeerRepositoryTest {

  @Autowired
  BeerRepository beerRepository;


  @Test
  void testSaveBeer() {

    Beer savedBeer = beerRepository.save(Beer.builder().beerName("My Beer").build());

    assertThat(savedBeer).isNotNull();
    assertThat(savedBeer.getId()).isNotNull();
  }
}