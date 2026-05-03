package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Hotel;

public interface HotelService {

	Hotel addHotel(Hotel hotel);

	Hotel updateHotel(Integer hotelId, Hotel hotel);
}
