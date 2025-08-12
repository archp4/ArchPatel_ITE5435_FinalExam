package com.ap.spring.finalex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ap.spring.finalex.model.CustomerModel;
import com.ap.spring.finalex.service.CustomerService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping
    public Flux<CustomerModel> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Mono<CustomerModel> getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    public Mono<CustomerModel> create(@RequestBody CustomerModel model) {
        return service.save(model);
    }

    @PutMapping("/{id}")
    public Mono<CustomerModel> update(@PathVariable String id, @RequestBody CustomerModel model) {
        return service.update(id, model);
    }

    @DeleteMapping("/{id}")
    public Mono<CustomerModel> delete(@PathVariable String id) {
        return service.delete(id);
    }
}
