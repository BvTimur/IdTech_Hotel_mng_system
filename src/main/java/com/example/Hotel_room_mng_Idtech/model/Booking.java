package com.example.Hotel_room_mng_Idtech.model;

import com.example.Hotel_room_mng_Idtech.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name="bookings")
public class Booking {

    @Id
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Long roomId;
    private LocalDateTime checkInDate;
    private LocalDateTime checkoutDate;
    private Integer guestNumber;

    private BookingStatus bookingStatus = BookingStatus.BOOKED;
}
