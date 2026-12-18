package com.example.Hotel_room_mng_Idtech.controller;


import com.example.Hotel_room_mng_Idtech.enums.BookingStatus;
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
    public Booking bookRoom(@RequestBody BookingDTO bookingDTO) {
        return bookingService.bookRoom(bookingDTO);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Booking getBookingById(@PathVariable Long id) {
        if (bookingService.existsById(id)) {
            return bookingService.findById(id);
        }
        throw new BookingNotFoundException("Booking with ID - " + id + " is not found.");
    }

    /// //////////////////////
    /// /NEED TO FIND BETTER APPROACH TO **EXCEPTIONS** !
    /// /////////////////////////


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Booking> getBookings() {
        return bookingService.findAll();
    }

    @PatchMapping("/{id}/cancel")
    @ResponseStatus(HttpStatus.OK)
    public Booking cancelBooking(@PathVariable Long id) {
        if (bookingService.existsById(id)) {
            return bookingService.cancelBooking(id);
        }
        throw new BookingNotFoundException("Booking with ID - " + id + " is not found.");
    }

    @PatchMapping("/{id}/check-in")
    public CustomerDetailsDTO checkInCustomerDetails(@PathVariable Long id) {
        if (bookingService.existsById(id)) {

            bookingService.approvedForCheckIn(id);
            Booking booking = bookingService.findById(id);

            return CustomerDetailsDTO.builder()
                    .firstName(booking.getFirstName())
                    .lastName(booking.getLastName())
                    .email(booking.getEmail())
                    .phoneNumber(booking.getPhoneNumber())
                    .build();
        }
        throw new BookingNotFoundException("Booking with ID - " + id + "is not found.");
    }


    /// /////////////////CONTROLLERS FILTERS////////////////////////////
    /// ///////////////////////////////////////////////////////////////////


    @GetMapping("/filters")
    public List<Booking> getByFilters(@RequestParam(required = false) String firstName,
                                      @RequestParam(required = false) String lastName,
                                      @RequestParam(required = false) String email,
                                      @RequestParam(required = false) String phoneNumber,
                                      @RequestParam(required = false) Long roomId,
                                      @RequestParam(required = false) String checkInDate,
                                      @RequestParam(required = false) String checkOutDate,
                                      @RequestParam(required = false) BookingStatus bookingStatus) {

        List<Booking> filteredBookings =
                bookingService.multipleFilters(
                        firstName,
                        lastName,
                        email,
                        phoneNumber,
                        roomId,
                        checkInDate,
                        checkOutDate,
                        bookingStatus
                );

        return filteredBookings;

        /// Need testing
        /// Testing completed - Result - positive
    }
}








