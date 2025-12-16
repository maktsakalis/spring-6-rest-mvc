package com.example.spring_6_rest_mvc.service;

import com.example.spring_6_rest_mvc.entities.Customer;
import com.example.spring_6_rest_mvc.exception.NotFoundException;
import com.example.spring_6_rest_mvc.mappers.CustomerMapper;
import com.example.spring_6_rest_mvc.model.CustomerDTO;
import com.example.spring_6_rest_mvc.repositories.CustomerRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
@RequiredArgsConstructor
public class CustomerServiceJPA implements CustomerService{

  private final CustomerMapper customerMapper;
  private final CustomerRepository customerRepository;

  @Override
  public void updateCustomerById(UUID customerId, CustomerDTO customerDTO) {
    Optional<Customer> existing = customerRepository.findById(customerId);

    if (existing.isPresent()) {
      existing.get().setName(customerDTO.getName());
      customerRepository.save(existing.get());
    }
  }

  @Override
  public void deleteById(UUID customerId) {
    customerRepository.deleteById(customerId);
  }

  @Override
  public CustomerDTO saveNewCustomer(CustomerDTO customerDTO) {
    Customer newCustomer =  customerRepository.save(customerMapper.customerDtoToCustomer(customerDTO));
    return customerMapper.customerToCustomerDto(newCustomer);
  }

  @Override
  public CustomerDTO getCustomerById(UUID uuid) {
    Optional<Customer> customer = customerRepository.findById(uuid);

    return customer.map(customerMapper::customerToCustomerDto).orElseThrow(NotFoundException::new);
  }

  @Override
  public List<CustomerDTO> getAllCustomers() {
    List<Customer> customers = customerRepository.findAll();

    return customerMapper.customersToCustomerDtos(customers);
  }
}
