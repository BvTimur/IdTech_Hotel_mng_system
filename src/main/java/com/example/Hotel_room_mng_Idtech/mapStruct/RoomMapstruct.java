package com.example.Hotel_room_mng_Idtech.mapStruct;

import com.example.Hotel_room_mng_Idtech.model.Room;
import com.example.Hotel_room_mng_Idtech.requestDTO.RoomDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoomMapstruct {

    RoomDTO toDTO(Room room);

    Room toEntity(RoomDTO roomDTO);

}
