package com.tcs.country.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.country.model.Country;
import com.tcs.country.repository.CountryRepository;

@Service
public class CountryService {

    @Autowired
    private CountryRepository countryRepository;

    // Get All Countries
    public List<Country> getAllCountries() {
        List<Country> list = new ArrayList<>();
        countryRepository.findAll().forEach(list::add);
        return list;
    }

    // Get Country By Code
    public Country getCountry(String code) {
        return countryRepository.findById(code).orElse(null);
    }

    // Add New Country
    public Country addCountry(Country country) {
        return countryRepository.save(country);
    }

    // Update Country
    public Country updateCountry(String code, String newName) {
        Country country = countryRepository.findById(code).orElse(null);
        if (country != null) {
            country.setName(newName);
            return countryRepository.save(country);
        }
        return null;
    }

    // Delete Country
    public void deleteCountry(String code) {
        countryRepository.deleteById(code);
    }
}