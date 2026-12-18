package com.example.Hotel_room_mng_Idtech.service;

import com.example.Hotel_room_mng_Idtech.enums.RoomStatus;
import com.example.Hotel_room_mng_Idtech.exception.RoomMaintenanceException;
import com.example.Hotel_room_mng_Idtech.exception.RoomNotFoundException;
import com.example.Hotel_room_mng_Idtech.mapStruct.RoomMapstruct;
import com.example.Hotel_room_mng_Idtech.model.Room;
import com.example.Hotel_room_mng_Idtech.repository.RoomRepository;
import com.example.Hotel_room_mng_Idtech.requestDTO.RoomDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final RoomMapstruct roomMapstruct;



    public Room save(Room room)
    {

        return roomRepository.save(room);
    }

    public List<Room> findAll()
    {
        return roomRepository.findAll();
    }

    public Room findById(Long id)
    {
        return roomRepository.findById(id)
                .orElseThrow(()->new RoomNotFoundException("Room ID not found"));
    }

    public Room checkInToRoom(Long id)
    {
        if(existsById(id)){
            Room room = roomRepository.findById(id).get();
            room.setRoomStatus(RoomStatus.OCCUPIED);
            return roomRepository.save(room);
        }
        throw new RoomNotFoundException("Room with ID -"+id+" not found");

    }

    public boolean existsById(Long id)
    {

        return roomRepository.existsById(id);

    }


    public RoomDTO markForMaintenance(Long id)
    {
        if(existsById(id))
        {

            Room room = findAll().stream()
                            .filter(x->x.getId().equals(id))
                                    .filter(x->x.getRoomStatus().equals(RoomStatus.AVAILABLE))
                                            .findFirst().orElseThrow(()->new RoomMaintenanceException("Room is not available for maintenace."));
            room.setRoomStatus(RoomStatus.OUT_OF_ORDER);
            roomRepository.save(room);
            return roomMapstruct.toDTO(room);
        }
        throw new RoomNotFoundException("Room with ID - "+id+" not found");
    }

    public RoomDTO markForAvailable(Long id)
    {
        if(existsById(id))
        {

            Room room = findAll().stream()
                    .filter(x->x.getId().equals(id))
                    .filter(x->x.getRoomStatus().equals(RoomStatus.OUT_OF_ORDER))
                    .findFirst().orElseThrow(()->new RoomMaintenanceException("Room cannot be available.Might be BOOKED or OCCUPIED."));
            room.setRoomStatus(RoomStatus.AVAILABLE);
            roomRepository.save(room);
            return roomMapstruct.toDTO(room);
        }
        throw new RoomNotFoundException("Room with ID - "+id+" not found");
    }



}
