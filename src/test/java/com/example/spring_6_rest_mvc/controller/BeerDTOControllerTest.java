package com.example.spring_6_rest_mvc.controller;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.spring_6_rest_mvc.exception.NotFoundException;
import com.example.spring_6_rest_mvc.mappers.BeerMapper;
import com.example.spring_6_rest_mvc.model.BeerDTO;
import com.example.spring_6_rest_mvc.repositories.BeerRepository;
import com.example.spring_6_rest_mvc.service.BeerService;
import com.example.spring_6_rest_mvc.service.BeerServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
//@WebMvcTest(BeerController.class)
class BeerDTOControllerTest {

  public static final String BEER_PATH = "/api/v1/beer";
  public static final String BEER_PATH_ID = "/api/v1/beer/{beerId}";

  @Autowired
  MockMvc mockMvc;

  @Autowired
  ObjectMapper objectMapper;

  @MockitoBean
  BeerService beerService;

  BeerServiceImpl beerServiceImpl;

  @Captor
  ArgumentCaptor<UUID> uuidArgumentCaptor;

  @Captor
  ArgumentCaptor<BeerDTO> beerArgumentCaptor;

  @Autowired
  BeerRepository beerRepository;

  @Autowired
  BeerMapper beerMapper;


  @BeforeEach
  void setUp() {
    beerServiceImpl = new BeerServiceImpl(beerRepository, beerMapper);
  }


  @Test
  void testUpdateBeer() throws Exception {

    BeerDTO beerDTO = beerServiceImpl.listBeers().get(0);

    mockMvc.perform(put(BEER_PATH_ID, beerDTO.getId())
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(beerDTO)))
        .andExpect(status().isNoContent());

    verify(beerService).updateBeerById(any(UUID.class), any(BeerDTO.class));

  }

  @Test
  void testCreateNewBeer() throws Exception {

    BeerDTO beerDTO = beerServiceImpl.listBeers().get(0);
    beerDTO.setVersion(null);
    beerDTO.setId(null);

    when(beerService.saveNewBeer(any(BeerDTO.class))).thenReturn(
        beerServiceImpl.listBeers().get(1));

    String beerStr = objectMapper.writeValueAsString(beerDTO);

    mockMvc.perform(
            post(BEER_PATH)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .content(beerStr))
        .andExpect(status().isCreated())
        .andExpect(header().exists("Location"));

  }

  @Test
  void testListBeers() throws Exception {

    when(beerService.listBeers()).thenReturn(beerServiceImpl.listBeers());

    mockMvc.perform(
            get(BEER_PATH)
                .accept(MediaType.APPLICATION_JSON)
        )
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$.length()", is(3)));

  }

  @Test
  void getBeerById() throws Exception {

    BeerDTO testBeerDTO = beerServiceImpl.listBeers().get(0);

    when(beerService.getBeerById(testBeerDTO.getId())).thenReturn(testBeerDTO);

    mockMvc.perform(get(BEER_PATH + "/" + testBeerDTO.getId())
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$.id", is(testBeerDTO.getId().toString())));
  }


  @Test
  void testDeleteBeer() throws Exception {

    BeerDTO testBeerDTO = beerServiceImpl.listBeers().get(0);

    mockMvc.perform(delete(BEER_PATH + "/" + testBeerDTO.getId())
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isNoContent());

    verify(beerService).deleteById(uuidArgumentCaptor.capture());

    assertThat(testBeerDTO.getId()).isEqualTo(uuidArgumentCaptor.getValue());
  }

  @Test
  void testThrowException() throws Exception {

    when(beerService.listBeers()).thenThrow(NotFoundException.class);

    mockMvc.perform(
            get(BEER_PATH)
                .accept(MediaType.APPLICATION_JSON)
        )
        .andExpect(status().isNotFound());
  }
}