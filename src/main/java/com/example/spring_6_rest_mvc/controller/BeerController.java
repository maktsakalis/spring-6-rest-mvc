package com.example.spring_6_rest_mvc.controller;

import com.example.spring_6_rest_mvc.exception.NotFoundException;
import com.example.spring_6_rest_mvc.model.BeerDTO;
import com.example.spring_6_rest_mvc.service.BeerService;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/beer")
public class BeerController {
  private final BeerService beerService;

  @DeleteMapping("{beerId}")
  public ResponseEntity deleteById(@PathVariable("beerId") UUID beerId){

    if(!beerService.deleteById(beerId)){
      throw new NotFoundException();
    }
    return new ResponseEntity(HttpStatus.NO_CONTENT);
  }

  @PutMapping("{beerId}")
  public ResponseEntity updateById(@PathVariable("beerId")UUID beerId, @RequestBody BeerDTO beerDTO){

    if (beerService.updateBeerById(beerId, beerDTO).isEmpty()){
        throw new NotFoundException();
    }

    return new ResponseEntity(HttpStatus.NO_CONTENT);
  }

  @PostMapping
  public ResponseEntity saveNewBeer(@RequestBody BeerDTO beerDTO){

    BeerDTO savedBeerDTO = beerService.saveNewBeer(beerDTO);

    HttpHeaders headers = new HttpHeaders();
    headers.add("Location", "/api/v1/beer/" + savedBeerDTO.getId().toString());

    return new ResponseEntity(headers, HttpStatus.CREATED);
  }


  @GetMapping
  public List<BeerDTO> listBeers(){
    return beerService.listBeers();
  }

  @GetMapping(value = "{beerId}")
  public BeerDTO getBeerById(@PathVariable("beerId") UUID beerId){

    log.debug("Get Beer by Id - in controller");

    return beerService.getBeerById(beerId).orElseThrow(NotFoundException::new);
  }

}