package com.example.Hotel_room_mng_Idtech.controller;

import com.example.Hotel_room_mng_Idtech.enums.RoomStatus;
import com.example.Hotel_room_mng_Idtech.exception.RoomMaintenanceException;
import com.example.Hotel_room_mng_Idtech.exception.RoomNotFoundException;
import com.example.Hotel_room_mng_Idtech.model.Room;
import com.example.Hotel_room_mng_Idtech.requestDTO.RoomDTO;
import com.example.Hotel_room_mng_Idtech.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {


    private final RoomService roomService;


    @PatchMapping("/{id}/maintenance")
    public RoomDTO activateMaintenance(@PathVariable Long id)
    {
       return roomService.markForMaintenance(id);
    }



    @ExceptionHandler(RoomMaintenanceException.class)
    public String notAbleToMaintenance(RoomMaintenanceException ex)
    {
        return ex.getMessage();
    }

    @PatchMapping("/{id}/available")
    public RoomDTO activateAvailability(@PathVariable Long id)
    {
        return roomService.markForAvailable(id);
    }

}
