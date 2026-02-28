package com.tcs.country.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.tcs.country.model.Country;

@Repository
public interface CountryRepository extends CrudRepository<Country, String> {

}