package com.example.room_management.repository;

import com.example.room_management.model.RoomHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomHistoryRepository extends JpaRepository<RoomHistory, Long> {
}
