package com.example.spring_6_rest_mvc.service;

import com.example.spring_6_rest_mvc.model.CustomerDTO;
import java.util.List;
import java.util.UUID;

public interface CustomerService {

  CustomerDTO getCustomerById(UUID uuid);

  List<CustomerDTO> getAllCustomers();

  CustomerDTO saveNewCustomer(CustomerDTO customerDTO);

  void updateCustomerById(UUID customerId, CustomerDTO customerDTO);

  void deleteById(UUID customerId);
}
