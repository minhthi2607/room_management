package com.example.room_management.service;

import com.example.room_management.model.Room;
import com.example.room_management.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    public Room findById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }

    public Room save(Room room) {
        return roomRepository.save(room);
    }

    //    public void updateRoom(Long id, Room room) {
//        Room existingRoom = roomRepository.findById(id).orElse(null);
//
//        if (existingRoom != null) {
//            existingRoom.setName(room.getName());
//            existingRoom.setStatus(room.getStatus());
//            existingRoom.setCapacity(room.getCapacity());
//            existingRoom.setPrice(room.getPrice());
//            roomRepository.save(existingRoom);
//        }
//    }
    public Room updateRoom(Long id, Room room) {
        return roomRepository.findById(id)
                .map(existingRoom -> {
                    existingRoom.setName(room.getName());
                    existingRoom.setStatus(room.getStatus());
                    existingRoom.setCapacity(room.getCapacity());
                    existingRoom.setPrice(room.getPrice());
                    return roomRepository.save(existingRoom);
                })
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + id));
    }


    public void deleteById(Long id) {
        roomRepository.deleteById(id);
    }
}
