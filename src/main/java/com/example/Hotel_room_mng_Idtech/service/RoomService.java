package com.example.Hotel_room_mng_Idtech.service;

import com.example.Hotel_room_mng_Idtech.model.Room;
import com.example.Hotel_room_mng_Idtech.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;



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
                .orElseThrow(()->new RuntimeException("Room ID not found"));
    }


}
