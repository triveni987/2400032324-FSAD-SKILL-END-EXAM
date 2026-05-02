package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository repo;

    public Hotel addHotel(Hotel h) {
        return repo.save(h);
    }

    public Hotel updateHotel(int id, Hotel newHotel) {
        Hotel h = repo.findById(id).orElse(null);

        if (h != null) {
            h.setName(newHotel.getName());
            h.setStatus(newHotel.getStatus());
            h.setDate(newHotel.getDate());
            return repo.save(h);
        }
        return null;
    }
}
