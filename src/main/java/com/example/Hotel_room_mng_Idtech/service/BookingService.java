package com.example.Hotel_room_mng_Idtech.service;

import com.example.Hotel_room_mng_Idtech.enums.BookingStatus;
import com.example.Hotel_room_mng_Idtech.enums.RoomStatus;
import com.example.Hotel_room_mng_Idtech.exception.BookingCancelException;
import com.example.Hotel_room_mng_Idtech.exception.CheckinException;
import com.example.Hotel_room_mng_Idtech.mapStruct.BookingMapstruct;
import com.example.Hotel_room_mng_Idtech.model.Booking;
import com.example.Hotel_room_mng_Idtech.model.Room;
import com.example.Hotel_room_mng_Idtech.repository.BookingRepository;
import com.example.Hotel_room_mng_Idtech.requestDTO.BookingDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingMapstruct bookingMapstruct;
    private final RoomService roomService;

    public Booking save(Booking booking)
    {
        return bookingRepository.save(booking);
    }

    public List<Booking> findAll()
    {
        return bookingRepository.findAll();
    }

    public Booking findById(Long id)
    {
        return bookingRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Booking ID not found"));
    }


    public Booking bookRoom(BookingDTO bookingDTO)
    {
        Booking booking = bookingMapstruct.toEntity(bookingDTO);
            return save(booking);
    }
    public boolean existsById(Long id)
    {
        return bookingRepository.existsById(id);
    }


    public Booking cancelBooking(Long id)
    {
        return findAll().stream()
                .filter(x->x.getId()==id)
                .filter(
                        x->!x.getBookingStatus().equals(BookingStatus.CANCELLED)
                &&    !x.getBookingStatus().equals(BookingStatus.CHECKED_OUT))
                .findAny()
                .orElseThrow(()->new BookingCancelException("Booking with ID "+id +" cannot be cancelled"))   ;
    }


    public Booking approvedForCheckIn(Long id)
    {
        return findAll().stream()
                .filter(x->x.getId()==id)
                .filter(x->x.getBookingStatus().equals(BookingStatus.BOOKED))
                .filter(x->roomService.findById(x.getRoomId()).getRoomStatus().equals(RoomStatus.AVAILABLE))
                .findAny().orElseThrow(()->new CheckinException("Checkin is not possible."));

    }

}
