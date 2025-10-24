package com.example.room_management.controller;

import com.example.room_management.model.Room;
import com.example.room_management.model.RoomHistory;
import com.example.room_management.repository.RoomHistoryRepository;
import com.example.room_management.service.RoomHistoryService;
import com.example.room_management.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/history")
public class RoomHistoryController {
    @Autowired
    RoomService roomService;

    @Autowired
    RoomHistoryService roomHistoryService;


    @PostMapping("/create/{id}")
    public String createHistory(@PathVariable Long id,
                                @ModelAttribute RoomHistory roomHistory,
                                RedirectAttributes redirectAttributes) {
        try {
            Room room = roomService.findById(id);
            roomHistory.setId(null); // ép tạo mới
            roomHistory.setRoom(room);
            roomHistory.calculateUsageAndTotal();

            System.out.println("===> RoomHistory trước khi lưu: " + roomHistory);

            roomHistoryService.save(roomHistory);
            redirectAttributes.addFlashAttribute("success", "Thêm lịch sử thu tiền thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/room/view/" + id;
    }

    @PostMapping("/mark-paid/{historyId}")
    public String markAsPaid(@PathVariable Long historyId, RedirectAttributes redirectAttributes) {
        try {
            RoomHistory history = roomHistoryService.findById(historyId);
            history.setPaid(true);
            roomHistoryService.save(history);

            redirectAttributes.addFlashAttribute("success", "Đã cập nhật trạng thái thu tiền thành công!");
            return "redirect:/room/view/" + history.getRoom().getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi cập nhật: " + e.getMessage());
            return "redirect:/room";
        }
    }




}
