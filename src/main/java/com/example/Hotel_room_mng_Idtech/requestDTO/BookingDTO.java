package com.example.Hotel_room_mng_Idtech.requestDTO;

import com.example.Hotel_room_mng_Idtech.enums.BookingStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Long roomId;
    private LocalDateTime checkInDate;
    private LocalDateTime checkOutDate;
    private Integer guestNumber;
    private BookingStatus bookingStatus;

}
