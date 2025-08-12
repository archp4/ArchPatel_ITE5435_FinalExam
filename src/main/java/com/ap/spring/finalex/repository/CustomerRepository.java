package com.ap.spring.finalex.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.ap.spring.finalex.model.CustomerModel;

public interface CustomerRepository extends ReactiveMongoRepository<CustomerModel, String>{

}
