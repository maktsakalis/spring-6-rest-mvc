package com.example.spring_6_rest_mvc.controller;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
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
import com.example.spring_6_rest_mvc.mappers.CustomerMapper;
import com.example.spring_6_rest_mvc.model.CustomerDTO;
import com.example.spring_6_rest_mvc.repositories.CustomerRepository;
import com.example.spring_6_rest_mvc.service.CustomerService;
import com.example.spring_6_rest_mvc.service.CustomerServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CustomerController.class)
class CustomerDTOControllerTest {

  @Autowired
  MockMvc mockMvc;

  @MockitoBean
  CustomerService customerService;

  CustomerServiceImpl customerServiceImpl;

  @Autowired
  ObjectMapper objectMapper;

  @Autowired
  CustomerMapper customerMapper;

  @Autowired
  CustomerRepository customerRepository;

  @BeforeEach
  void setUp() {
    customerServiceImpl = new CustomerServiceImpl(customerMapper, customerRepository);
  }

  @Test
  void testUpdate() throws Exception {

    CustomerDTO customerDTO = customerServiceImpl.getAllCustomers().get(0);

    mockMvc.perform(put("/api/v1/customer/" + customerDTO.getId())
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(customerDTO)))
        .andExpect(status().isNoContent());

    verify(customerService).updateCustomerById(any(UUID.class), any(CustomerDTO.class));

  }

  @Test
  void testSaveNewCustomer() throws Exception {

    CustomerDTO newCustomerDTO = customerServiceImpl.getAllCustomers().get(0);
    newCustomerDTO.setId(null);
    newCustomerDTO.setVersion(null);

    when(customerService.saveNewCustomer(any(CustomerDTO.class)))
        .thenReturn(customerServiceImpl.getAllCustomers().get(1));

    mockMvc.perform(
            post("/api/v1/customer")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newCustomerDTO)))
        .andExpect(status().isCreated())
        .andExpect(header().exists("Location"));
  }

  @Test
  public void testGetAllCustomers() throws Exception {

    when(customerService.getAllCustomers()).thenReturn(customerServiceImpl.getAllCustomers());

    mockMvc.perform(get("/api/v1/customer").accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$.length()", is(3)));
  }


  @Test
  public void testGetCustomerById() throws Exception {

    CustomerDTO testCustomerDTO = customerServiceImpl.getAllCustomers().get(0);

    when(customerService.getCustomerById(testCustomerDTO.getId())).thenReturn(testCustomerDTO);

    mockMvc.perform(
            get("/api/v1/customer/" + testCustomerDTO.getId()).accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$.id", is(testCustomerDTO.getId().toString())));

  }


  @Test
  void testDeleteCustomer() throws Exception {
    CustomerDTO customerDTO = customerServiceImpl.getAllCustomers().get(0);

    mockMvc.perform(
        delete("/api/v1/customer/" + customerDTO.getId())
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isNoContent());

    ArgumentCaptor<UUID> uuidArgumentCaptor = ArgumentCaptor.forClass(UUID.class);
    verify(customerService).deleteById(uuidArgumentCaptor.capture());

    assertThat(customerDTO.getId()).isEqualTo(uuidArgumentCaptor.getValue());

  }

  @Test
  void testCustomerException() throws Exception {

    when(customerService.getAllCustomers()).thenThrow(NotFoundException.class);

    mockMvc.perform(get("/api/v1/customer").accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isNotFound())
        .andExpect(result -> assertEquals("Value not found!", result.getResponse()
            .getErrorMessage()));
  }
}