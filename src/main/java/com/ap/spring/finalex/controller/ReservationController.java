package com.ap.spring.finalex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ap.spring.finalex.model.ReservationModel;
import com.ap.spring.finalex.service.ReservationService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
public class ReservationController {
	
	@Autowired
	private ReservationService service;
	
	@GetMapping("/reservations/all")
    public Flux<ReservationModel> getAll() {
        return service.getAll();
    }

    @GetMapping("/reservations/{id}")
    public Mono<ReservationModel> getById(@PathVariable String id) {
        return service.getById(id);
    }
	
    
    @PutMapping("/reservations/{id}")
    public Mono<ReservationModel> update(@PathVariable String id, @RequestBody ReservationModel model) {
        return service.update(id, model);
    }

    @DeleteMapping("/reservations/{id}")
    public Mono<ReservationModel> delete(@PathVariable String id) {
        return service.delete(id);
    }
}
