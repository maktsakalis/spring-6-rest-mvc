package com.example.spring_6_rest_mvc.repositories;

import com.example.spring_6_rest_mvc.entities.Beer;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeerRepository extends JpaRepository<Beer, UUID> {

}
