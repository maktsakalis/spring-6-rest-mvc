package com.example.spring_6_rest_mvc.service;

import com.example.spring_6_rest_mvc.entities.Beer;
import com.example.spring_6_rest_mvc.mappers.BeerMapper;
import com.example.spring_6_rest_mvc.model.BeerDTO;
import com.example.spring_6_rest_mvc.repositories.BeerRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Primary
@RequiredArgsConstructor
public class BeerServiceJPA implements BeerService {

  private final BeerRepository beerRepository;
  private final BeerMapper beerMapper;

  @Override
  public void deleteById(UUID beerId) {
    beerRepository.deleteById(beerId);
  }

  @Override
  public void updateBeerById(UUID beerId, BeerDTO beerDTO) {

    Optional<Beer> existing = beerRepository.findById(beerId);

    if (existing.isPresent()) {
      existing.get().setBeerName(beerDTO.getBeerName());
      existing.get().setPrice(beerDTO.getPrice());
      existing.get().setUpc(beerDTO.getUpc());
      existing.get().setQuantityOnHand(beerDTO.getQuantityOnHand());

      beerRepository.save(existing.get());
    }
  }

  @Override
  public List<BeerDTO> listBeers() {
    return beerMapper.beersToBeerDtos(beerRepository.findAll());
  }

  @Override
  public Optional<BeerDTO> getBeerById(UUID id) {

    log.debug("Get Beer by Id - in service. Id: " + id.toString());

//    return Optional.ofNullable(beerMapper.beerToBeerDto(beerRepository.findById(id).orElse(null)));
    return beerRepository.findById(id).map(beerMapper::beerToBeerDto);
  }


  @Override
  public BeerDTO saveNewBeer(BeerDTO beerDTO) {

    BeerDTO savedBeerDTO = BeerDTO.builder()
//        .id(UUID.randomUUID())
        .version(1)
        .createdDate(LocalDateTime.now())
        .updateDate(LocalDateTime.now())
        .beerName(beerDTO.getBeerName())
        .beerStyle(beerDTO.getBeerStyle())
        .quantityOnHand(beerDTO.getQuantityOnHand())
        .upc(beerDTO.getUpc())
        .price(beerDTO.getPrice())
        .build();

    Beer newBeer = beerRepository.save(beerMapper.beerDtoToBeer(savedBeerDTO));
    return beerMapper.beerToBeerDto(newBeer);
  }
}
