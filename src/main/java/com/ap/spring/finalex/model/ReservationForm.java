package com.ap.spring.finalex.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservationForm {
	private String firstName;
	private String lastName;
	private int numberOfPassengers;
	private String travelClass;
	private String phoneNumber;
	private LocalTime time;
	private LocalDate dateOfDeparting;
	
	
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public int getNumberOfPassengers() {
		return numberOfPassengers;
	}
	public void setNumberOfPassengers(int numberOfPassengers) {
		this.numberOfPassengers = numberOfPassengers;
	}
	public String getTravelClass() {
		return travelClass;
	}
	public void setTravelClass(String travelClass) {
		this.travelClass = travelClass;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public LocalTime getTime() {
		return time;
	}
	public void setTime(LocalTime time) {
		this.time = time;
	}
	public LocalDate getDateOfDeparting() {
		return dateOfDeparting;
	}
	public void setDateOfDeparting(LocalDate dateOfDeparting) {
		this.dateOfDeparting = dateOfDeparting;
	}
	
	
	@Override
	public String toString() {
		return "ReservationForm [firstName=" + firstName + ", lastName=" + lastName + ", numberOfPassengers="
				+ numberOfPassengers + ", travelClass=" + travelClass + ", phoneNumber=" + phoneNumber + ", time="
				+ time + ", dateOfDeparting=" + dateOfDeparting + "]";
	}
	
	

}
