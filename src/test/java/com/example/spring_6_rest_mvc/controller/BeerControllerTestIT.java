package com.example.spring_6_rest_mvc.controller;



import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import com.example.spring_6_rest_mvc.model.BeerDTO;
import com.example.spring_6_rest_mvc.repositories.BeerRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
class BeerControllerTestIT {


  @Autowired
  BeerController beerController;

  @Autowired
  BeerRepository beerRepository;


  @Test
  void testListBeers() {

    List<BeerDTO> beerDTOList= beerController.listBeers();

    assertThat(beerDTOList.size()).isEqualTo(3);

  }


  @Rollback
  @Transactional
  @Test
  void testEmptyBeers() {
    beerRepository.deleteAll();

    List<BeerDTO> beerDTOList= beerController.listBeers();

    assertThat(beerDTOList.size()).isEqualTo(0);

  }
}