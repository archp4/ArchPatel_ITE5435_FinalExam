package com.ap.spring.finalex.controller;

import com.ap.spring.finalex.model.TransactionModel;
import com.ap.spring.finalex.service.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @GetMapping
    public Flux<TransactionModel> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Mono<TransactionModel> getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    public Mono<TransactionModel> create(@RequestBody TransactionModel model) {
        return service.save(model);
    }

    @PutMapping("/{id}")
    public Mono<TransactionModel> update(@PathVariable String id, @RequestBody TransactionModel model) {
        return service.update(id, model);
    }

    @DeleteMapping("/{id}")
    public Mono<TransactionModel> delete(@PathVariable String id) {
        return service.delete(id);
    }
}
