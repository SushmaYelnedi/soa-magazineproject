package com.klef.soa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.entity.Magazine;
import com.klef.soa.service.MagazineService;

@RestController
@RequestMapping("/magazine")
public class MagazineController
{
  @Autowired
  private MagazineService service;

  @GetMapping("/")
  public String demo()
  {
    return "Spring Boot Project";
  }

  @PostMapping("/add")
  public ResponseEntity<Magazine> addMagazine(@RequestBody Magazine m)
  {
    Magazine magazine = service.addMagazine(m);
    return ResponseEntity.status(201).body(magazine);
  }

  @GetMapping("/displayall")
  public ResponseEntity<List<Magazine>> displayAllMagazines()
  {
    List<Magazine> magazines = service.displayAllMagazines();
    return ResponseEntity.status(200).body(magazines);
  }

  @GetMapping("/display")
  public ResponseEntity<?> displayMagazineById(@RequestParam Long id)
  {
    Magazine magazine = service.displayMagazineById(id);

    if (magazine != null)
    {
      return ResponseEntity.status(200).body(magazine);
    }
    else
    {
      return ResponseEntity.status(404).body("Magazine ID Not Found");
    }
  }

  @PutMapping("/update")
  public ResponseEntity<?> updateMagazine(@RequestBody Magazine magazine)
  {
    Magazine m = service.updateMagazine(magazine);

    if (m != null)
    {
      return ResponseEntity.ok(m);
    }
    else
    {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Magazine ID Not Found");
    }
  }

  @DeleteMapping("/delete/{id}")
  public ResponseEntity<String> deleteMagazineById(@PathVariable Long id)
  {
    String message = service.deleteMagazineById(id);
    return new ResponseEntity<>(message, HttpStatus.OK);
  }

  @GetMapping("/displaybyname/{name}")
  public ResponseEntity<List<Magazine>> displayMagazinesByName(@PathVariable String name)
  {
    List<Magazine> magazines = service.displayMagazineByName(name);
    return ResponseEntity.status(200).body(magazines);
  }

  @GetMapping("/displaybytype/{type}")
  public ResponseEntity<List<Magazine>> displayMagazinesByType(@PathVariable String type)
  {
    List<Magazine> magazines = service.displayMagazineByType(type);
    return ResponseEntity.status(200).body(magazines);
  }
}