package com.example.spring_6_rest_mvc.repositories;

import com.example.spring_6_rest_mvc.entities.Customer;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

}
