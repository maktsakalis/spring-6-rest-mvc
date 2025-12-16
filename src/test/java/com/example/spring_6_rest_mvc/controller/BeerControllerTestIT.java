package com.example.spring_6_rest_mvc.controller;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.spring_6_rest_mvc.entities.Beer;
import com.example.spring_6_rest_mvc.exception.NotFoundException;
import com.example.spring_6_rest_mvc.mappers.BeerMapper;
import com.example.spring_6_rest_mvc.model.BeerDTO;
import com.example.spring_6_rest_mvc.repositories.BeerRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.Headers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
class BeerControllerTestIT {


  @Autowired
  BeerController beerController;

  @Autowired
  BeerRepository beerRepository;

  @Autowired
  BeerMapper beerMapper;


  @Test
  void testBeerIsNotFound() {

    assertThrows(NotFoundException.class, () -> beerController.getBeerById(UUID.randomUUID()));
  }

  @Test
  void testGetById() {

    Beer beer = beerRepository.findAll().get(0);

    BeerDTO beerDTO = beerController.getBeerById(beer.getId());

    assertThat(beerDTO).isNotNull();
  }

  @Test
  void testListBeers() {

    List<BeerDTO> beerDTOList = beerController.listBeers();

    assertThat(beerDTOList.size()).isEqualTo(3);

  }


  @Rollback
  @Transactional
  @Test
  void testEmptyBeers() {
    beerRepository.deleteAll();

    List<BeerDTO> beerDTOList = beerController.listBeers();

    assertThat(beerDTOList.size()).isEqualTo(0);
  }

  @Rollback
  @Transactional
  @Test
  void testSaveNewBeer() {

    BeerDTO beerDTO = BeerDTO.builder().beerName("New Beer").build();
    ResponseEntity responseEntity = beerController.saveNewBeer(beerDTO);

    HttpHeaders headers = responseEntity.getHeaders();

    Beer savedBeer = beerRepository.findById(
        UUID.fromString(headers.getLocation().getPath().split("/")[4])).get();

    assertThat(savedBeer).isNotNull();

    assertThat(beerRepository.count()).isEqualTo(4);
    assertThat(responseEntity).isNotNull();
    assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    assertThat(responseEntity.getHeaders().size()).isEqualTo(1);
  }

  @Rollback
  @Transactional
  @Test
  void testUpdateBeer() {

    Beer savedBeer = beerRepository.findAll().get(0);
    BeerDTO newBeer = beerMapper.beerToBeerDto(savedBeer);
    newBeer.setId(null);
    newBeer.setVersion(null);
    newBeer.setBeerName("makis tsakalis");

    beerController.updateById(savedBeer.getId(), newBeer);

    assertThat(beerRepository.findById(savedBeer.getId()).get().getBeerName()).isEqualTo(
        "makis tsakalis");
    assertThat(beerRepository.count()).isEqualTo(3);
  }

  @Test
  void testUpdateNotFoundException() {

    assertThrows(NotFoundException.class, () -> beerController.updateById(UUID.randomUUID(), BeerDTO.builder()
        .build()));

  }

  @Test
  void testDeleteNotFound() {

    assertThrows(NotFoundException.class, () -> beerController.deleteById(UUID.randomUUID()));

  }


  @Test
  void testDeleteById() {

    Beer savedBeer = beerRepository.findAll().get(0);

    assertEquals(beerController.deleteById(savedBeer.getId()), Boolean.TRUE);


  }
}