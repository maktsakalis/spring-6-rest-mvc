package com.example.spring_6_rest_mvc.controller;


import com.example.spring_6_rest_mvc.model.CustomerDTO;
import com.example.spring_6_rest_mvc.service.CustomerService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
@RestController
public class CustomerController {

  private final CustomerService customerService;

  @PutMapping("{customerId}")
  public ResponseEntity updateCustomerByID(@PathVariable("customerId") UUID customerId,
      @RequestBody CustomerDTO customerDTO){

    customerService.updateCustomerById(customerId, customerDTO);

    return new ResponseEntity(HttpStatus.NO_CONTENT);
  }

  @PostMapping
  public ResponseEntity handlePost(@RequestBody CustomerDTO customerDTO){
    CustomerDTO savedCustomerDTO = customerService.saveNewCustomer(customerDTO);

    HttpHeaders headers = new HttpHeaders();
    headers.add("Location", "/api/v1/customer/" + savedCustomerDTO.getId().toString());

    return new ResponseEntity(headers, HttpStatus.CREATED);
  }

  @RequestMapping(method = RequestMethod.GET)
  public List<CustomerDTO> listAllCustomers(){
    return customerService.getAllCustomers();
  }

  @RequestMapping(value = "{customerId}", method = RequestMethod.GET)
  public CustomerDTO getCustomerById(@PathVariable("customerId") UUID id){
    return customerService.getCustomerById(id);
  }

  @DeleteMapping("{customerId}")
  public ResponseEntity deleteCustomer(@PathVariable UUID customerId){
    customerService.deleteById(customerId);

    return new ResponseEntity(HttpStatus.NO_CONTENT);
  }
}