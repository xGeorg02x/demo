package com.example.demo.service;

import com.example.demo.entity.Country;
import com.example.demo.entity.Users;
import com.example.demo.repository.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.List;

@Service



public class service {



    @Bean
    public CommandLineRunner runner(Repository repository) {
        return new CommandLineRunner() {

            @Override
            public void run(String... args) throws Exception {
                for (int i = 0; i < 5; i++) {

                    Country[] countries = Country.values();
                    Country randomCountry = countries[i % countries.length];


                    Users user = new Users("Name" + i, i + 1, randomCountry);

                    repository.save(user);

                }
            }
        };
    }

    

}