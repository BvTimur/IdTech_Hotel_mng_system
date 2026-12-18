package com.example.Hotel_room_mng_Idtech.requestDTO;

import com.example.Hotel_room_mng_Idtech.enums.RoomStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomDTO {

    private Long id;
    private RoomStatus roomStatus;

}
