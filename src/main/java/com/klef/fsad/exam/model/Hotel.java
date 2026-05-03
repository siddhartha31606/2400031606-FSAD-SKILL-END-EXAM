package com.klef.fsad.exam.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "hotel")
public class Hotel {

	@Id
	@NotNull(message = "Hotel ID must not be null")
	@Column(name = "hotel_id", nullable = false)
	private Integer hotelId;

	@NotBlank(message = "Hotel name is required")
	@Column(nullable = false, length = 100)
	private String name;

	@NotNull(message = "Date is required")
	@FutureOrPresent(message = "Date must be today or a future date")
	@Column(nullable = false)
	private LocalDate date;

	@NotBlank(message = "Status is required")
	@Column(nullable = false, length = 30)
	private String status;

	@NotBlank(message = "City is required")
	@Column(nullable = false, length = 60)
	private String city;

	@NotBlank(message = "Address is required")
	@Column(nullable = false, length = 200)
	private String address;

	@NotNull(message = "Rating is required")
	@Positive(message = "Rating must be greater than zero")
	@Column(nullable = false)
	private Double rating;

	public Integer getHotelId() {
		return hotelId;
	}

	public void setHotelId(Integer hotelId) {
		this.hotelId = hotelId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}
}
