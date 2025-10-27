package com.example.room_management.service;

import com.example.room_management.model.RoomHistory;
import com.example.room_management.repository.RoomHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomHistoryService {
    @Autowired
    private RoomHistoryRepository roomHistoryRepository;

    public RoomHistory save(RoomHistory history) {
        return roomHistoryRepository.save(history);
    }

    public RoomHistory findById(Long id) {
        return roomHistoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch sử thu tiền với ID: " + id));
    }


    public List<RoomHistory> findAll() {
        return roomHistoryRepository.findAll();
    }

    public void deleteById(Long id) {
        roomHistoryRepository.deleteById(id);
    }
}

