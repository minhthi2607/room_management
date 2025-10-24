package com.example.room_management.controller;

import com.example.room_management.model.Room;
import com.example.room_management.model.User;
import com.example.room_management.service.RoomService;
import com.example.room_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoomService roomService;

    @GetMapping
    public String index(Model model) {
        List<User> users = userService.findAllUser();
        model.addAttribute("users", users);
        return "user/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("user", new User());
        List<Room> rooms = roomService.findAll();
        model.addAttribute("rooms", rooms);
        return "user/create";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        User user = userService.findById(id);
        model.addAttribute("user", user);
        List<Room> rooms = roomService.findAll();
        model.addAttribute("rooms", rooms);
        return  "user/edit";
    }

    @PostMapping("/create")
    public String store(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
        try{
            userService.save(user);
            redirectAttributes.addFlashAttribute("success", "Thêm user thành công");
        }
        catch (RuntimeException  e){
        redirectAttributes.addFlashAttribute("error", e.getMessage());
        return "redirect:/user/create";
        }
        return "redirect:/user";

    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute User user) {
        userService.updateUser(id, user);
        return  "redirect:/user";
    }

    @GetMapping("delete/{id}")
    public String delete(@PathVariable Long id) {
        userService.deleteById(id);
        return "redirect:/user";
    }

}
