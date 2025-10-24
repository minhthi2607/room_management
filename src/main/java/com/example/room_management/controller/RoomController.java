package com.example.room_management.controller;

import com.example.room_management.model.Room;
import com.example.room_management.model.RoomHistory;
import com.example.room_management.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("room")

public class RoomController {

    @Autowired
    private RoomService roomService;

    @GetMapping
    public String index(Model model) {
        List<Room> rooms = roomService.findAll();
        model.addAttribute("rooms", rooms);
        return "room/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("room", new Room());
        return "room/create";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Room room = roomService.findById(id);
        model.addAttribute("room", room);
        return "room/edit";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        Room room = roomService.findById(id);
        List<RoomHistory> histories = room.getHistories();
        model.addAttribute("room", room);
        model.addAttribute("history", new RoomHistory());
        model.addAttribute("histories", histories);
        return "room/view";
    }

    @PostMapping("/create")
    public String store(@ModelAttribute Room room) {
        roomService.save(room);
        return "redirect:/room";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Room room) {
        roomService.updateRoom(id, room);
        return "redirect:/room";
    }

    @GetMapping("delete/{id}")
    public String deleteRooom(@PathVariable Long id) {
        roomService.deleteById(id);
        return "redirect:/room";
    }
}
