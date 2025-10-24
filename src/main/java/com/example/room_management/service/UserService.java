package com.example.room_management.service;

import com.example.room_management.model.Room;
import com.example.room_management.model.User;
import com.example.room_management.repository.RoomRepository;
import com.example.room_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoomRepository roomRepository;

    public List<User> findAllUser() {
        return userRepository.findAll();
    }

    public User findByUserName(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User save(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email đã tồn tại");
        }
        if (userRepository.existsByPhone(user.getPhone())) {
            throw new RuntimeException("Số điện thoại đã tồn tại");
        }

        if (user.getRoom() != null) {
            Room room = roomRepository.findById(user.getRoom().getId()).orElseThrow(() -> new RuntimeException("Phòng không tồn tại"));
            int currentCount  = room.getUsers() != null ? room.getUsers().size() : 0;

            if(currentCount >= room.getCapacity()) {
                throw new RuntimeException("Phòng đã đầy, không thể thêm người");
            }
            room.setStatus(true);
            roomRepository.save(room);
        }
        return userRepository.save(user);
    }


    public void updateUser(Long id, User user) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        if (userRepository.existsByEmailAndIdNot(user.getEmail(), id)) {
            throw new RuntimeException("Email đã tồn tại");
        }

        if (userRepository.existsByPhoneAndIdNot(user.getPhone(), id)) {
            throw new RuntimeException("Số điện thoại đã tồn tại");
        }

        if (user.getRoom() != null &&
                (existingUser.getRoom() == null || !existingUser.getRoom().getId().equals(user.getRoom().getId()))) {

            Room room = roomRepository.findById(user.getRoom().getId())
                    .orElseThrow(() -> new RuntimeException("Phòng không tồn tại"));

            int currentCount = room.getUsers() != null ? room.getUsers().size() : 0;
            if (currentCount >= room.getCapacity()) {
                throw new RuntimeException("Phòng đã đầy, không thể chuyển thêm người vào");
            }

            existingUser.setRoom(room);
        }

        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setUsername(user.getUsername());

        userRepository.save(existingUser);
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }


}
