package com.example.Hotel_room_mng_Idtech.repository;

import com.example.Hotel_room_mng_Idtech.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
}
