package com.ap.spring.finalex.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "transactions")
public class TransactionModel {
	@Id
	private String id;
	private String details;
	private String listOfDish;
	private String date;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	public String getListOfDish() {
		return listOfDish;
	}
	public void setListOfDish(String listOfDish) {
		this.listOfDish = listOfDish;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
	@Override
	public String toString() {
		return "TransactionModel [id=" + id + ", details=" + details + ", listOfDish=" + listOfDish + ", date=" + date
				+ "]";
	}
	
	
	
}
