package com.example.spring_6_rest_mvc.mappers;

import com.example.spring_6_rest_mvc.entities.Beer;
import com.example.spring_6_rest_mvc.model.BeerDTO;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BeerMapper {


  Beer beerDtoToBeer(BeerDTO beerDTO);

  BeerDTO beerToBeerDto(Beer beer);


  List<Beer> beerDtosToBeers(List<BeerDTO> beerDTOs);

  List<BeerDTO> beersToBeerDtos(List<Beer> beers);
}
