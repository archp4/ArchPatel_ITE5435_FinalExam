package com.ap.spring.finalex.service;

import java.util.Date;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ap.spring.finalex.model.CustomerModel;
import com.ap.spring.finalex.model.ReservationForm;
import com.ap.spring.finalex.model.ReservationModel;
import com.ap.spring.finalex.model.TransactionModel;
import com.ap.spring.finalex.repository.CustomerRepository;
import com.ap.spring.finalex.repository.ReservationRepository;
import com.ap.spring.finalex.repository.TransactionRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
@Service
@Transactional
public class ReservationService {
	@Autowired
	private ReservationRepository repository;
	@Autowired 
	private CustomerRepository customerRepository;
	@Autowired
	private TransactionRepository transactionRepository;
	
	
	public Flux<ReservationModel> getAll() {
		return repository.findAll().switchIfEmpty(Flux.empty());
	}

	public Mono<ReservationModel> getById(final String id) {
		return repository.findById(id);
	}

	public Mono<ReservationModel> update(final String id, final ReservationModel model) {
		return repository.save(model);
	}

	public Mono<ReservationModel> save(final ReservationForm form) {
		CustomerModel customerModel = new CustomerModel();
		TransactionModel transactionModel = new TransactionModel();
		transactionModel.setDate(form.getDateOfDeparting().toString());
		transactionModel.setDetails("Time: "+ form.getTime() +", Traval Class: "+form.getTravelClass());
		transactionModel.setListOfDish("Pav Bhaji, Egg Rice, Breadm Milk, Salad");
		transactionModel = transactionRepository.save(transactionModel).block();
		customerModel.setDetails("Name: "+ form.getLastName() +", " + form.getFirstName()+ ", Number: " + form.getPhoneNumber());
		customerModel.setAddress("Deafult");
		ReservationModel reservation = new ReservationModel();
		reservation.setTicketNumber(String.valueOf(form.getNumberOfPassengers()));
		reservation.setDetails(form.toString());
		reservation.setDate((new Date()).toString());
		Mono<ReservationModel> result = repository.save(reservation);
		customerModel.setReservation(result.block().getId());
		Mono<CustomerModel> customerModelMono = customerRepository.save(customerModel);
		System.out.print(customerModelMono.block());
		return result;
	}

	public Mono<ReservationModel> delete(final String id) {
		final Mono<ReservationModel> dbRecord = getById(id);
		if (Objects.isNull(dbRecord)) {
			return Mono.empty();
		}

		return getById(id).switchIfEmpty(Mono.empty()).filter(Objects::nonNull).flatMap(
				employeeToBeDeleted -> repository.delete(employeeToBeDeleted).then(Mono.just(employeeToBeDeleted)));
	}

}
