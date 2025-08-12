package com.ap.spring.finalex.service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ap.spring.finalex.model.CustomerModel;
import com.ap.spring.finalex.repository.CustomerRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Transactional
public class CustomerService {
	@Autowired
	private CustomerRepository repository;
	
	public Flux<CustomerModel> getAll() {
		return repository.findAll().switchIfEmpty(Flux.empty());
	}

	public Mono<CustomerModel> getById(final String id) {
		return repository.findById(id);
	}

	public Mono<CustomerModel> update(final String id, final CustomerModel model) {
		return repository.save(model);
	}

	public Mono<CustomerModel> save(final CustomerModel customer) {
		return repository.save(customer);
	}

	public Mono<CustomerModel> delete(final String id) {
		final Mono<CustomerModel> dbRecord = getById(id);
		if (Objects.isNull(dbRecord)) {
			return Mono.empty();
		}

		return getById(id).switchIfEmpty(Mono.empty()).filter(Objects::nonNull).flatMap(
				employeeToBeDeleted -> repository.delete(employeeToBeDeleted).then(Mono.just(employeeToBeDeleted)));
	}
}
