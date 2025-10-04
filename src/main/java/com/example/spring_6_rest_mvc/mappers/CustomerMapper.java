package com.example.spring_6_rest_mvc.mappers;

import com.example.spring_6_rest_mvc.entities.Customer;
import com.example.spring_6_rest_mvc.model.CustomerDTO;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

  Customer customerDtoToCustomer(CustomerDTO customerDTO);

  CustomerDTO customerToCustomerDto(Customer customer);


  List<Customer> customerDtosToCustomers(List<CustomerDTO> customerDTOs);

  List<CustomerDTO> customersToCustomerDtos(List<Customer> customers);


}
