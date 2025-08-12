package com.ap.spring.finalex.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.ap.spring.finalex.model.ReservationModel;

public interface ReservationRepository extends ReactiveMongoRepository<ReservationModel, String>{

}
