package com.example.Hotel_room_mng_Idtech.model;

import com.example.Hotel_room_mng_Idtech.enums.RoomStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="rooms")
@Data
public class Room {

    @Id
    private Long id;

    @Enumerated(EnumType.STRING)
    private RoomStatus roomStatus;
}
