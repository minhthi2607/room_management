package com.example.room_management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"room"})
@Entity
@Table(name="room_histories")
public class RoomHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    private int month;
    private int year;

    // ⚡ Số điện
    private Double oldElectricNumber;   // chỉ số cũ
    private Double newElectricNumber;   // chỉ số mới
    private Double electricRate;        // giá mỗi kWh

    // 💧 Số nước
    private Double oldWaterNumber;      // chỉ số cũ
    private Double newWaterNumber;      // chỉ số mới
    private Double waterRate;           // giá mỗi m³

    // 💰 Tự động tính toán
    private Double electricUsed;        // newElectric - oldElectric
    private Double waterUsed;           // newWater - oldWater
    private Double totalAmount;         // tổng tiền = room.price + tiền điện + tiền nước

    private Boolean paid = false;       // đã thu tiền hay chưa
    private LocalDate createdAt = LocalDate.now();

    @PrePersist
    @PreUpdate
    public void calculateUsageAndTotal() {
        // 1️⃣ Tính lượng điện + nước tiêu thụ
        if (oldElectricNumber != null && newElectricNumber != null)
            electricUsed = newElectricNumber - oldElectricNumber;

        if (oldWaterNumber != null && newWaterNumber != null)
            waterUsed = newWaterNumber - oldWaterNumber;

        // 2️⃣ Lấy giá phòng
        double roomPrice = room != null && room.getPrice() != null ? room.getPrice() : 0.0;

        // 3️⃣ Tính tổng tiền
        totalAmount =
                roomPrice +
                        (electricUsed != null ? electricUsed * (electricRate != null ? electricRate : 0.0) : 0.0) +
                        (waterUsed != null ? waterUsed * (waterRate != null ? waterRate : 0.0) : 0.0);
    }

    public Boolean isPaid() {
        return paid;
    }


}
