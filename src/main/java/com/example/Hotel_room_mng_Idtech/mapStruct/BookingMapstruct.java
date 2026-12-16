package com.example.Hotel_room_mng_Idtech.mapStruct;

import com.example.Hotel_room_mng_Idtech.model.Booking;
import com.example.Hotel_room_mng_Idtech.requestDTO.BookingDTO;
import com.example.Hotel_room_mng_Idtech.responseDTO.CustomerDetailsDTO;
import jakarta.persistence.ManyToOne;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingMapstruct {

    BookingDTO toDTO(Booking booking);

    Booking toEntity(BookingDTO bookingDTO);



}
