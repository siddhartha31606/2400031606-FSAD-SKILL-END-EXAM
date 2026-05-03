package com.klef.fsad.exam.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;
import com.klef.fsad.exam.service.HotelService;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class HotelServiceImpl implements HotelService {

	private final HotelRepository hotelRepository;

	public HotelServiceImpl(HotelRepository hotelRepository) {
		this.hotelRepository = hotelRepository;
	}

	@Override
	public Hotel addHotel(Hotel hotel) {
		if (hotel.getHotelId() == null) {
			throw new ResponseStatusException(BAD_REQUEST, "Hotel ID must be provided manually and cannot be null");
		}
		if (hotelRepository.existsById(hotel.getHotelId())) {
			throw new ResponseStatusException(CONFLICT, "Hotel already exists with ID: " + hotel.getHotelId());
		}
		return hotelRepository.save(hotel);
	}

	@Override
	public Hotel updateHotel(Integer hotelId, Hotel hotel) {
		Hotel existingHotel = hotelRepository.findById(hotelId)
			.orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Hotel not found with ID: " + hotelId));

		existingHotel.setName(hotel.getName());
		existingHotel.setDate(hotel.getDate());
		existingHotel.setStatus(hotel.getStatus());
		existingHotel.setCity(hotel.getCity());
		existingHotel.setAddress(hotel.getAddress());
		existingHotel.setRating(hotel.getRating());

		return hotelRepository.save(existingHotel);
	}
}
