package com.example.Hotel_room_mng_Idtech.service;

import com.example.Hotel_room_mng_Idtech.enums.RoomStatus;
import com.example.Hotel_room_mng_Idtech.exception.GeneralExceptionResponse;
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




    public Room getRoom(Long id){
        if(existsById(id))
        {
            return  roomRepository.findById(id).get();
        }
        throw new RoomNotFoundException("Room with ID -"+id+" not found");
    }

    public RoomDTO save(Room room)
    {
        return  roomMapstruct.toDTO(roomRepository.save(room));
    }

    public List<RoomDTO> findAll()
    {
        return roomRepository.findAll().
                stream()
                .map(roomMapstruct::toDTO)
                .toList();
    }

    public RoomDTO findById(Long id)
    {
             return roomMapstruct.toDTO(getRoom(id));
                }

    public Room checkInToRoom(Long id)
    {
        if(existsById(id)){
            Room room = roomRepository.findById(id).get();
            room.setRoomStatus(RoomStatus.OCCUPIED);
            return roomRepository.save(room);
        }
        throw new RoomNotFoundException("Room ID - "+ id + "not found");

    }

    public boolean existsById(Long id)
    {

        return roomRepository.existsById(id);

    }


    public RoomDTO markForMaintenance(Long id)
    {
            Room room = getRoom(id);
            room.setRoomStatus(RoomStatus.OUT_OF_ORDER);
              return save(room); ///Transaction 1
            }

    public RoomDTO markForAvailable(Long id)
    {
        Room room = getRoom(id);
        room.setRoomStatus(RoomStatus.AVAILABLE);
        return save(room);
           }



}
