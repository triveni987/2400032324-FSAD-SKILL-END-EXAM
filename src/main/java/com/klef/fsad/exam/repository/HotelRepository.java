package com.klef.fsad.exams.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exams.model.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Integer> {

}