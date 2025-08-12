package com.ap.spring.finalex.service;

import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ap.spring.finalex.model.TransactionModel;
import com.ap.spring.finalex.repository.TransactionRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Transactional
public class TransactionService {
	@Autowired
	private TransactionRepository repository;
	
	public Flux<TransactionModel> getAll() {
		return repository.findAll().switchIfEmpty(Flux.empty());
	}

	public Mono<TransactionModel> getById(final String id) {
		return repository.findById(id);
	}

	public Mono<TransactionModel> update(final String id, final TransactionModel model) {
		return repository.save(model);
	}

	public Mono<TransactionModel> save(final TransactionModel transaction) {
		return repository.save(transaction);
	}

	public Mono<TransactionModel> delete(final String id) {
		final Mono<TransactionModel> dbRecord = getById(id);
		if (Objects.isNull(dbRecord)) {
			return Mono.empty();
		}

		return getById(id).switchIfEmpty(Mono.empty()).filter(Objects::nonNull).flatMap(
				employeeToBeDeleted -> repository.delete(employeeToBeDeleted).then(Mono.just(employeeToBeDeleted)));
	}
}
