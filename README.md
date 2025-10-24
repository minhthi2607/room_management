# 🏠 Room Management System
**Quản lý phòng trọ - Spring Boot + Thymeleaf + Hibernate**

---

## 📋 Mô tả dự án

Ứng dụng **Room Management System** giúp **chủ trọ quản lý phòng, người thuê và lịch sử thu tiền hàng tháng** một cách dễ dàng.  
Hệ thống tập trung vào việc **tự động tính toán chi phí điện, nước và tiền phòng**, đồng thời hỗ trợ lưu trữ, hiển thị và đánh dấu trạng thái thanh toán.

---

## 🚀 Công nghệ sử dụng

| Công nghệ | Mô tả |
|------------|-------|
| **Java 17+** | Ngôn ngữ chính |
| **Spring Boot** | Framework backend |
| **Spring Data JPA (Hibernate)** | ORM để thao tác CSDL |
| **Thymeleaf** | Template engine cho view |
| **Bootstrap 5** | Giao diện UI |
| **MySQL** | Cơ sở dữ liệu chính |
| **Lombok** | Giảm boilerplate code |
| **Maven** | Quản lý dependency |

---

## ⚙️ Cấu trúc dự án

---

## 🗄️ Cấu trúc cơ sở dữ liệu

### **1. `rooms`**
| Cột | Kiểu | Mô tả |
|------|------|-------|
| id | BIGINT | Khóa chính |
| name | VARCHAR | Tên phòng |
| price | DOUBLE | Giá phòng |
| capacity | INT | Sức chứa |
| status | BOOLEAN | `true`: đã thuê / `false`: trống |

### **2. `users`**
| Cột | Kiểu | Mô tả |
|------|------|-------|
| id | BIGINT | Khóa chính |
| username | VARCHAR | Tên người thuê |
| phone | VARCHAR | SĐT |
| email | VARCHAR | Email |
| room_id | BIGINT | FK → `rooms.id` |

### **3. `room_histories`**
| Cột | Kiểu | Mô tả |
|------|------|-------|
| id | BIGINT | Khóa chính |
| room_id | BIGINT | FK → `rooms.id` |
| month | INT | Tháng thu |
| year | INT | Năm thu |
| oldElectricNumber / newElectricNumber | DOUBLE | Chỉ số điện |
| oldWaterNumber / newWaterNumber | DOUBLE | Chỉ số nước |
| electricRate / waterRate | DOUBLE | Giá điện / nước |
| electricUsed / waterUsed | DOUBLE | Mức tiêu thụ |
| totalAmount | DOUBLE | Tổng tiền phải thu |
| paid | BOOLEAN | Đã thu tiền hay chưa |
| createdAt | DATE | Ngày tạo bản ghi |

---

## 💡 Chức năng chính

| Tính năng | Mô tả | Trạng thái |
|------------|--------|-------------|
| 🔹 Quản lý phòng | Xem, thêm, cập nhật trạng thái phòng | ✅ |
| 🔹 Quản lý người thuê | Liên kết người thuê với từng phòng | ✅ |
| 🔹 Lịch sử thu tiền | Thêm, xem lịch sử thu tiền | ✅ |
| 🔹 Tự động tính tiền | Dựa trên chỉ số điện/nước và giá | ✅ |
| 🔹 Đánh dấu đã thu tiền | Thay đổi trạng thái `paid` | ✅ |
| 🔹 Flash message | Hiển thị thông báo thành công/thất bại | ✅ |
| 🔹 Giao diện thân thiện | Sử dụng Bootstrap + layout fragments | ✅ |

---

## 🔄 Luồng hoạt động

### 1️⃣ Danh sách phòng
- **URL:** `/room`
- Hiển thị tất cả phòng, trạng thái (trống / đã thuê)
- Click vào một phòng → `/room/view/{id}`

### 2️⃣ Chi tiết phòng
- **URL:** `/room/view/{id}`
- Hiển thị:
    - Thông tin phòng
    - Danh sách người thuê
    - Lịch sử thu tiền
- Có nút **"Thêm lịch sử"** (hiện modal tạo mới)

### 3️⃣ Tạo mới lịch sử thu tiền
- Form gửi `POST` đến `/history/create/{roomId}`
- Tự động tính toán:
  ```java
  totalAmount = roomPrice + (electricUsed * electricRate) + (waterUsed * waterRate);

