package com.example.demo.entity;

import jakarta.persistence.*;

@jakarta.persistence.Entity


public class Users {
    @Id
    @GeneratedValue
    private Long id;
    private String firstName;
    private Integer age;

    @Enumerated(EnumType.STRING)
    @Column(name = "country")
    private Country country;

    public Users() {}

    public Users(String firstName, Integer age, Country country) {
        this.firstName = firstName;
        this.age = age;
        this.country = country;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

}
