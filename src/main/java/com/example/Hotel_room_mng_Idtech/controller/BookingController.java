package com.example.Hotel_room_mng_Idtech.controller;


import com.example.Hotel_room_mng_Idtech.exception.BookingCancelException;
import com.example.Hotel_room_mng_Idtech.exception.BookingNotFoundException;
import com.example.Hotel_room_mng_Idtech.mapStruct.BookingMapstruct;
import com.example.Hotel_room_mng_Idtech.model.Booking;
import com.example.Hotel_room_mng_Idtech.requestDTO.BookingDTO;
import com.example.Hotel_room_mng_Idtech.responseDTO.CustomerDetailsDTO;
import com.example.Hotel_room_mng_Idtech.service.BookingService;
import com.sun.source.tree.LambdaExpressionTree;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;


    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public Booking bookRoom(@RequestBody BookingDTO bookingDTO){
           return  bookingService.bookRoom(bookingDTO);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Booking getBookingById(@PathVariable Long id)
    {
        if(bookingService.existsById(id)){
            return bookingService.findById(id);
        }
        throw new BookingNotFoundException("Booking with ID - "+ id +"is not found.");
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Booking> getBookings()
    {
        return bookingService.findAll();
    }

    @PatchMapping("/{id}/cancel")
    @ResponseStatus(HttpStatus.OK)
    public Booking cancelBooking(@PathVariable Long id)
    {
        if(bookingService.existsById(id))
        {
            return bookingService.cancelBooking(id);
        }
        throw new BookingNotFoundException("Booking with ID - "+ id +"is not found.");
    }

    @PatchMapping("/{id}/check-in")
    public CustomerDetailsDTO checkInCustomerDetails(@PathVariable Long id)
    {
        if(bookingService.existsById(id))
        {
            Booking booking = bookingService.findById(id);
            return CustomerDetailsDTO.builder()
                    .firstName(booking.getFirstName())
                    .lastName(booking.getLastName())
                    .email(booking.getEmail())
                    .phoneNumber(booking.getPhoneNumber())
                    .build();
        }
        throw new BookingNotFoundException("Booking with ID - "+ id +"is not found.");
    }







    @ExceptionHandler(BookingCancelException.class)
    public String bookingCancelEffect(BookingCancelException ex)
    {
        return ex.getMessage();
    }


    @ExceptionHandler(BookingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String bookingNotFound(BookingNotFoundException ex)
    {
        return ex.getMessage();
    }

}
