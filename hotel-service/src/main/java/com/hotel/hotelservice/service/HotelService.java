package com.hotel.hotelservice.service;

import com.hotel.hotelservice.entity.Hotel;
import com.hotel.hotelservice.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository repository;

    public HotelService(HotelRepository repository) {
        this.repository = repository;
    }

    public List<Hotel> getAllHotels() {
        return repository.findAll();
    }

    public Hotel getHotelById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Hotel not found"));
    }

    public Hotel saveHotel(Hotel hotel) {
        return repository.save(hotel);
    }

    public Hotel updateHotel(Long id, Hotel hotel) {
        Hotel existing = getHotelById(id);

        existing.setHotelName(hotel.getHotelName());
        existing.setAddress(hotel.getAddress());
        existing.setCity(hotel.getCity());
        existing.setDescription(hotel.getDescription());
        existing.setStarRating(hotel.getStarRating());

        return repository.save(existing);
    }

    public void deleteHotel(Long id) {
        repository.delete(getHotelById(id));
    }
}