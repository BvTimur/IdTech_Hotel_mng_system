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
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;


    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public BookingDTO bookRoom(@Valid @RequestBody BookingDTO bookingDTO) {
        return bookingService.bookRoom(bookingDTO);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BookingDTO getBookingById(@PathVariable Long id) {

        return bookingService.findById(id);
    }

    /// //////////////////////
    /// /NEED TO FIND BETTER APPROACH TO **EXCEPTIONS** !
    /// YOU JUST DID IT  :-*, :-P,xD,0_o ,o_0,(_!_),( y ),(. ) ( .)
    /// /////////////////////////


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<BookingDTO> getBookings() {
        return bookingService.findAll();
    }

    @PatchMapping("/{id}/cancel")
    @ResponseStatus(HttpStatus.OK)
    public BookingDTO cancelBooking(@PathVariable Long id) {

        return bookingService.cancelBooking(id);
          }

    @PatchMapping("/{id}/check-in")
    public CustomerDetailsDTO checkInCustomerDetails(@PathVariable Long id) {
       return bookingService.checkInProcedure(id);
    }


    /// /////////////////CONTROLLERS FILTERS////////////////////////////
    /// ///////////////////////////////////////////////////////////////////


    @GetMapping("/filters")
    public List<BookingDTO> getByFilters(@RequestParam(required = false) String firstName,
                                      @RequestParam(required = false) String lastName,
                                      @RequestParam(required = false) String email,
                                      @RequestParam(required = false) String phoneNumber,
                                      @RequestParam(required = false) Long roomId,
                                      @RequestParam(required = false) String checkInDate,
                                      @RequestParam(required = false) String checkOutDate,
                                      @RequestParam(required = false) BookingStatus bookingStatus) {

        List<BookingDTO> filteredBookings =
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








