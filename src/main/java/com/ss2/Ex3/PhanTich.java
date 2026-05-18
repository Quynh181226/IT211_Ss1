package com.ss2.Ex3;

public class PhanTich {
//PHẦN 1: PHÂN TÍCH LOGIC
//1. Vai trò của HTTP Status Codes trong việc xây dựng API vững chắc (Robust API):
//
//Tính tiêu chuẩn: HTTP Status Codes là ngôn ngữ chung giữa Server và Client. Thay vì phải đọc nội dung (body) để biết thành công hay thất bại, Client chỉ cần kiểm tra mã code (2xx, 4xx, 5xx).
//Phân luồng xử lý: Giúp Client quyết định hành động tiếp theo (ví dụ: 401 thì chuyển hướng trang login, 404 thì hiển thị thông báo không tìm thấy, 500 thì báo lỗi hệ thống).
//Tiết kiệm tài nguyên: Client không cần parse JSON/XML nếu mã trạng thái đã chỉ ra lỗi rõ ràng.
//2. Tại sao trả về null thay vì ResponseEntity với HttpStatus.NOT_FOUND lại gây hại?
//
//Gây hiểu lầm: Nếu trả về null kèm mã 200 OK, Client sẽ tưởng rằng yêu cầu thành công và cố gắng truy cập vào các thuộc tính của đối tượng, dẫn đến lỗi NullPointerException hoặc hiển thị dữ liệu trống rỗng vô lý trên giao diện.
//Khó debug: Client không biết được là do server không tìm thấy dữ liệu hay server trả về dữ liệu rỗng một cách cố ý. Trả về 404 giúp khẳng định: "Đường dẫn/Tài nguyên này không tồn tại".
//3. Tại sao Jackson Dataformat XML là cần thiết cho Content Negotiation?
//
//Mặc định, Spring Boot sử dụng thư viện Jackson để chuyển đổi Object sang JSON.
//Để hỗ trợ XML, ta cần thư viện jackson-dataformat-xml. Nó cho phép Spring tự động nhận diện header Accept từ request của client (ví dụ: application/xml) để chuyển đổi dữ liệu đầu ra sang định dạng tương ứng mà không cần viết lại code logic.
//PHẦN 3: KIỂM THỬ VỚI POSTMAN
//Để kiểm tra tính năng Content Negotiation:
//
//Lấy dữ liệu dạng JSON:
//
//Method: GET
//URL: http://localhost:8080/api/items/1
//Headers: Thêm Accept: application/json
//Kết quả: Trả về JSON, Status 200 OK.
//Lấy dữ liệu dạng XML:
//
//Method: GET
//URL: http://localhost:8080/api/items/1
//Headers: Thêm Accept: application/xml
//Kết quả: Trả về cấu trúc <Item><id>1</id>...</Item>, Status 200 OK.
//Kiểm tra lỗi 404:
//
//Method: GET
//URL: http://localhost:8080/api/items/999 (ID không tồn tại)
//Kết quả: Status 404 Not Found, Body trống.
//Kiểm tra POST (Tạo mới):
//
//Method: POST
//Body (raw JSON): {"id": 3, "name": "Táo", "quantity": 20, "price": 30000}
//Kết quả: Status 201 Created.
//Kiểm tra DELETE:
//
//Method: DELETE
//URL: http://localhost:8080/api/items/1
//Kết quả: Status 204 No Content (Xóa thành công).
//Thử lại lần nữa với ID 1 -> Trả về 404 Not Found.
}
