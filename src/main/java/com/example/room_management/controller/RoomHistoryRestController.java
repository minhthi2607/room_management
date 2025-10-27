package com.example.room_management.controller;

import com.example.room_management.model.Room;
import com.example.room_management.model.RoomHistory;
import com.example.room_management.service.RoomHistoryService;
import com.example.room_management.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/rooms/{roomId}/histories")
@CrossOrigin(origins = "*") // Cho phép test từ Postman / frontend
public class RoomHistoryRestController {

    @Autowired
    private RoomHistoryService roomHistoryService;

    @Autowired
    private RoomService roomService;

    // ✅ Lấy danh sách lịch sử của 1 phòng cụ thể
    @GetMapping
    public List<RoomHistory> getHistoriesByRoom(@PathVariable Long roomId) {
        Room room = roomService.findById(roomId);
        return room.getHistories();
    }

    // ✅ Lấy chi tiết 1 lịch sử thu tiền (theo id)
    @GetMapping("/{historyId}")
    public RoomHistory getHistoryById(@PathVariable Long roomId, @PathVariable Long historyId) {
        RoomHistory history = roomHistoryService.findById(historyId);
        if (history == null || !history.getRoom().getId().equals(roomId)) {
            throw new RuntimeException("Không tìm thấy lịch sử trong phòng này");
        }
        return history;
    }

    // ✅ Tạo mới lịch sử thu tiền cho phòng
    @PostMapping
    public RoomHistory createHistory(@PathVariable Long roomId, @RequestBody RoomHistory history) {
        Room room = roomService.findById(roomId);
        history.setId(null); // ép tạo mới
        history.setRoom(room);
        history.calculateUsageAndTotal();
        return roomHistoryService.save(history);
    }

    // ✅ Đánh dấu là đã thanh toán
    @PutMapping("/{historyId}/mark-paid")
    public RoomHistory markAsPaid(@PathVariable Long roomId, @PathVariable Long historyId) {
        RoomHistory history = roomHistoryService.findById(historyId);
        if (history == null || !history.getRoom().getId().equals(roomId)) {
            throw new RuntimeException("Không tìm thấy lịch sử cần cập nhật");
        }

        history.setPaid(true);
        return roomHistoryService.save(history);
    }

}
