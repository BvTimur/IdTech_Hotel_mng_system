    package com.example.Hotel_room_mng_Idtech.model;

    import com.example.Hotel_room_mng_Idtech.enums.BookingStatus;
    import com.fasterxml.jackson.annotation.JsonFormat;
    import jakarta.persistence.*;
    import jakarta.validation.constraints.Email;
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
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String firstName;
        private String lastName;

        @Email
        private String email;
        private String phoneNumber;
        private Long roomId;

        @JsonFormat(pattern = "dd-MMM-yyyy / HH:mm")
        private LocalDateTime checkInDate;

        @JsonFormat(pattern = "dd-MMM-yyyy / HH:mm")
        private LocalDateTime checkOutDate;
        private Integer guestNumber;

        @Enumerated(EnumType.STRING)
        private BookingStatus bookingStatus = BookingStatus.BOOKED;
    }
