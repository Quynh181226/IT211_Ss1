package com.ss2.Ex5;

public class PhanTich {
    //PHẦN 1: PHÂN TÍCH LOGIC
    //1. Thiết kế API Endpoints & HTTP Methods:
    //Để đại diện cho 3 điều ước, chúng ta sẽ chọn các hành động thực tế:
    //
    //Điều ước 1: Tìm việc làm (Tạo mới cơ hội)
    //POST /api/wishes/career: Sử dụng POST vì đây là hành động tạo ra một thực thể "công việc" mới.
    //Điều ước 2: Cải thiện sức khỏe (Cập nhật trạng thái)
    //PUT /api/wishes/health: Sử dụng PUT để cập nhật trạng thái sức khỏe hiện tại của người dùng.
    //Điều ước 3: Xin lời khuyên thông thái (Lấy thông tin)
    //GET /api/wishes/wisdom: Sử dụng GET để nhận một câu danh ngôn hoặc lời khuyên ngẫu nhiên từ thần đèn.
    //2. Mã trạng thái HTTP (Status Codes):
    //200 OK / 201 Created: Khi điều ước được thực hiện thành công.
    //403 Forbidden: Khi người dùng đã dùng hết 3 lượt ước (Vi phạm giới hạn nghiệp vụ).
    //400 Bad Request: Khi điều ước không hợp lệ (ví dụ: ước giàu có - sai quy tắc) hoặc gửi thiếu dữ liệu (thiếu trường thông tin trong JSON).
    //3. Lưu trữ lịch sử:
    //Sử dụng một List<WishHistory> lưu trong bộ nhớ (In-memory) để ghi lại: Tên điều ước, trạng thái (Thành công/Thất bại), thông báo lỗi (nếu có) và thời gian thực hiện.




    //PHẦN 3: HƯỚNG DẪN KIỂM THỬ (POSTMAN)
    //Kiểm tra Điều ước 1 (POST):
    //
    //URL: http://localhost:8080/api/wishes/career
    //Body (JSON): {"job": "Lập trình viên"} -> Trả về 200 OK.
    //        Body (JSON): {"job": "giàu có"} -> Trả về 400 Bad Request.
    //Kiểm tra Điều ước 2 (PUT):
    //
    //URL: http://localhost:8080/api/wishes/health
    //Body (JSON): {"point": 100} -> Trả về 200 OK.
    //Kiểm tra Điều ước 3 (GET):
    //
    //URL: http://localhost:8080/api/wishes/wisdom -> Trả về 200 OK và lời khuyên.
    //Kiểm tra Giới hạn (Lần thứ 4):
    //
    //Sau khi thực hiện thành công 3 điều ước bất kỳ, gửi thêm 1 yêu cầu nữa.
    //Kết quả: Trả về 403 Forbidden với JSON: {"message": "Thần đèn đã hết lượt ước!"}.
    //Xem lịch sử:
    //
    //URL: http://localhost:8080/api/wishes/history (GET).
    //Bạn sẽ thấy danh sách tất cả các lần gọi API, bao gồm cả những lần bị từ chối.
}
