package com.klef.fsad.exam.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.service.HotelService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/hotels")
@Validated
public class HotelController {

	private final HotelService hotelService;

	public HotelController(HotelService hotelService) {
		this.hotelService = hotelService;
	}

	@PostMapping
	public ResponseEntity<Hotel> addHotel(@Valid @RequestBody Hotel hotel) {
		return new ResponseEntity<>(hotelService.addHotel(hotel), HttpStatus.CREATED);
	}

	@PutMapping("/{hotelId}")
	public ResponseEntity<Hotel> updateHotel(@PathVariable Integer hotelId, @Valid @RequestBody Hotel hotel) {
		return ResponseEntity.ok(hotelService.updateHotel(hotelId, hotel));
	}
}
