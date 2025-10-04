package com.example.spring_6_rest_mvc.bootstrap;

import com.example.spring_6_rest_mvc.entities.Beer;
import com.example.spring_6_rest_mvc.entities.Customer;
import com.example.spring_6_rest_mvc.model.BeerStyle;
import com.example.spring_6_rest_mvc.repositories.BeerRepository;
import com.example.spring_6_rest_mvc.repositories.CustomerRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class Datainitializer implements CommandLineRunner {


  private final CustomerRepository customerRepository;
  private final BeerRepository beerRepository;

  @Override
  public void run(String... args) {
    initializeBeers();
    initializeCustomers();
  }

  private void initializeBeers() {
    if (beerRepository.count() == 0) {
      Beer beer1 = Beer.builder()

          .version(1)
          .beerName("Galaxy Cat")
          .beerStyle(BeerStyle.PALE_ALE)
          .upc("12356")
          .price(new BigDecimal("12.99"))
          .quantityOnHand(122)
          .createdDate(LocalDateTime.now())
          .updateDate(LocalDateTime.now())
          .build();

      Beer beer2 = Beer.builder()

          .version(1)
          .beerName("Crank")
          .beerStyle(BeerStyle.PALE_ALE)
          .upc("12356222")
          .price(new BigDecimal("11.99"))
          .quantityOnHand(392)
          .createdDate(LocalDateTime.now())
          .updateDate(LocalDateTime.now())
          .build();

      Beer beer3 = Beer.builder()

          .version(1)
          .beerName("Sunshine City")
          .beerStyle(BeerStyle.IPA)
          .upc("12356")
          .price(new BigDecimal("13.99"))
          .quantityOnHand(144)
          .createdDate(LocalDateTime.now())
          .updateDate(LocalDateTime.now())
          .build();

      beerRepository.save(beer1);
      beerRepository.save(beer2);
      beerRepository.save(beer3);
    }
  }

  private void initializeCustomers() {

    if (customerRepository.count() == 0) {
      Customer customer1 = Customer.builder()

          .name("Customer 1")
          .version(1)
          .createdDate(LocalDateTime.now())
          .updateDate(LocalDateTime.now())
          .build();

      Customer customer2 = Customer.builder()

          .name("Customer 2")
          .version(1)
          .createdDate(LocalDateTime.now())
          .updateDate(LocalDateTime.now())
          .build();

      Customer customer3 = Customer.builder()

          .name("Customer 3")
          .version(1)
          .createdDate(LocalDateTime.now())
          .updateDate(LocalDateTime.now())
          .build();

      customerRepository.save(customer1);
      customerRepository.save(customer2);
      customerRepository.save(customer3);
    }
  }
}
