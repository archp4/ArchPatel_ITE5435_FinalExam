package com.ap.spring.finalex.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.ap.spring.finalex.model.TransactionModel;


public interface TransactionRepository extends ReactiveMongoRepository<TransactionModel, String>{

}
