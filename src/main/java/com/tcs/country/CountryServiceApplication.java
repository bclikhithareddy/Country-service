package com.tcs.country;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.tcs.country.model.Country;
import com.tcs.country.service.CountryService;

@SpringBootApplication
public class CountryServiceApplication implements CommandLineRunner {

    @Autowired
    private CountryService service;

    public static void main(String[] args) {
        SpringApplication.run(CountryServiceApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("All Countries:");
        service.getAllCountries().forEach(System.out::println);

        System.out.println("\nGet Country IN:");
        System.out.println(service.getCountry("IN"));

        System.out.println("\nAdd New Country:");
        service.addCountry(new Country());
        service.getAllCountries().forEach(System.out::println);

        System.out.println("\nUpdate Country:");
        service.updateCountry("JP", "Japan Updated");
        System.out.println(service.getCountry("JP"));

        System.out.println("\nDelete Country:");
        service.deleteCountry("JP");
        service.getAllCountries().forEach(System.out::println);
    }
}