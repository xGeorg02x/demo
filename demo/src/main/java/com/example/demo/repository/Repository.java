package com.example.demo.repository;

import com.example.demo.entity.Country;
import com.example.demo.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Repository extends JpaRepository<Users, Long> {
    List<Users> findByCountryNotOrderByAgeAsc(Country country);

}
