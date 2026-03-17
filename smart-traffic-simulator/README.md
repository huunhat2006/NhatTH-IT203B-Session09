# DỰ ÁN:  HỆ THỐNG MÔ PHỎNG GIAO THÔNG THÔNG MINH (SMART TRAFFIC SIMULATOR)


## I. THÔNG TIN CHUNG
- **Nhóm trưởng:** Đặng Quốc Toàn
- **Số lượng thành viên:** 10
- **Ngôn ngữ:** Java 8+

---

## II. CẤU TRÚC THƯ MỤC DỰ ÁN
Mọi người tuân thủ cấu trúc package này để khi merge code không bị lỗi.

```text
smart-traffic-simulator/
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/traffic/
    │   │       ├── entity/
    │   │       │   ├── Vehicle.java              <-- Abstract class (TV 02)
    │   │       │   ├── StandardVehicle.java      <-- Xe thường (TV 02)
    │   │       │   ├── PriorityVehicle.java      <-- Xe cứu thương (TV 02)
    │   │       │   └── VehicleType.java          <-- Enum: MOTORBIKE, CAR, AMBULANCE
    │   │       ├── engine/
    │   │       │   ├── SimulationEngine.java     <-- Quản lý Thread Pool (TV 07)
    │   │       │   ├── IntersectionManager.java  <-- Quản lý Lock ngã tư (TV 04)
    │   │       │   └── Lane.java                 <-- Quản lý hàng đợi xe (TV 04)
    │   │       ├── pattern/
    │   │       │   ├── state/
    │   │       │   │   ├── TrafficLight.java     <-- Context (TV 03)
    │   │       │   │   ├── TrafficLightState.java<-- Interface State (TV 03)
    │   │       │   │   ├── RedState.java         <-- Cụ thể (TV 03)
    │   │       │   │   ├── YellowState.java      <-- Cụ thể (TV 03)
    │   │       │   │   └── GreenState.java       <-- Cụ thể (TV 03)
    │   │       │   ├── observer/
    │   │       │   │   ├── Subject.java          <-- Interface cho đèn (TV 06)
    │   │       │   │   └── Observer.java         <-- Interface cho xe (TV 06)
    │   │       │   └── factory/
    │   │       │       └── VehicleFactory.java   <-- Tạo xe ngẫu nhiên (TV 05)
    │   │       ├── exception/
    │   │       │   ├── TrafficJamException.java  <-- Custom Exception (TV 09)
    │   │       │   └── CollisionException.java   <-- Custom Exception (TV 09)
    │   │       ├── util/
    │   │       │   ├── LoggerUtils.java          <-- In log màu mè cho đẹp (TV 08)
    │   │       │   ├── Constants.java            <-- Chứa thời gian đèn, vận tốc (TV 08)
    │   │       │   └── ConfigLoader.java         <-- Đọc file cấu hình (TV 08)
    │   │       └── Main.java                 <-- Menu & Khởi chạy
    │   └── resources/
    │       └── config.properties                 <-- File cấu hình thông số
    └── test/
        └── java/com/traffic/
            ├── TrafficLightTest.java             <-- Test logic đèn (TV 10)
            └── ConcurrencyTest.java              <-- Stress test đa luồng (TV 10)
```
## III. PHÂN CÔNG NHIỆM VỤ

| STT | Thành viên    | Nhiệm vụ chính                | Chi tiết                                                                                                    |
|:----|:--------------|:------------------------------|:------------------------------------------------------------------------------------------------------------|
| 01  | Toàn (Leader) | Kiến trúc & Menu              | Tạo cấu trúc Project, viết file Main.java điều hướng, Review và Merge code.                                 |
| 02  |   Hoàng       | Vehicle Entities              | Thiết kế lớp Vehicle (Abstract) và các lớp con (Xe máy, Ô tô, Xe tải). Đảm bảo tính LSP và OCP.             | 
| 03  |   Dương       | Traffic Light (State Pattern) | Cài đặt TrafficLight và 3 trạng thái (Xanh, Vàng, Đỏ). Xử lý logic chuyển trạng thái theo thời gian.        | 
| 04  |   Huy         | Intersection Manager          | Quản lý "Vùng giao lộ". Sử dụng ReentrantLock hoặc Semaphore để giới hạn số xe trong giao lộ cùng lúc.      | 
| 05  |   Quang       | Vehicle Factory               | Cài đặt VehicleFactory để sinh ngẫu nhiên xe. Quản lý các thuộc tính tốc độ, độ ưu tiên của xe cứu thương.  | 
| 06  |   Nhật        | Signal System (Observer)      | Cài đặt Observer Pattern. Đèn giao thông là Subject, các Xe là Observers để nhận biết khi nào được đi/dừng. | 
| 07  |   Minh        | Simulation Engine             | Sử dụng ExecutorService (Thread Pool) để quản lý vòng đời của hàng trăm xe (Thread Lifecycle).              | 
| 08  |   Bách        | Monitoring & Statistics       | Dùng Java 8 Stream API để thống kê lưu lượng. Ghi log trạng thái hệ thống theo thời gian thực.              | 
| 09  |   Thành       | Exception & Safety            | Định nghĩa các Custom Exceptions. Viết cơ chế check va chạm (Collision) và kẹt xe (Traffic Jam).            | 
| 10  |   Phong       | Quality Assurance (Tester)    | Viết Unit Test với JUnit 5. Thực hiện Stress Test (đẩy 100 xe cùng lúc) để kiểm tra Race Condition.         | 
