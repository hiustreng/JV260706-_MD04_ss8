# Hệ thống đặt lịch khám

Mở thư mục appointment-lab trong IntelliJ IDEA, chọn pom.xml gốc và JDK 21 trở lên. Tải Maven dependencies.

Chạy ba lớp main theo thứ tự

1. DoctorServiceApplication — cổng 8082
2. PatientServiceApplication — cổng 8081
3. AppointmentServiceApplication — cổng 8083

## Kiểm tra

POST http://localhost:8083/api/v1/appointments

    {"patientName":"An","doctorId":1,"reason":"Kham"}

GET http://localhost:8083/api/v1/appointments/patient/1

GET http://localhost:8083/api/v1/doctors/search?name=huong

Dừng Doctor Service rồi gửi 5 yêu cầu đặt lịch để quan sát Circuit Breaker và fallback. Dừng Patient Service rồi gọi API bệnh nhân để thử Retry. Gửi 6 yêu cầu tìm kiếm trong 10 giây để thử Rate Limiter.

Các dịch vụ trả dữ liệu mẫu trong bộ nhớ. Nếu cổng bị trùng với dự án khác, dừng ứng dụng đang dùng cổng đó hoặc cấu hình PORT và các biến DOCTOR_URL, PATIENT_URL tương ứng.