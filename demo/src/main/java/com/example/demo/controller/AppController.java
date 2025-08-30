package com.example.demo.controller;

import com.example.demo.entity.Country;
import com.example.demo.entity.Users;
import com.example.demo.repository.Repository;
import com.example.demo.service.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user-api/v1")
public class AppController {

    private final Repository repository;

    public AppController(Repository repository) {
        this.repository = repository;
    }

    @GetMapping("/users")
    public List<Users> doGet(){
        return repository.findAll();
    }

    @PostMapping("/users")
    public ResponseEntity<Users> createUser(@RequestBody Users user) {
        Users savedUser = repository.save(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping("/additional-info")
    public List<Users> getUsersNotFromCountry(@RequestParam Country country) {
        return repository.findByCountryNotOrderByAgeAsc(country);
    }

}