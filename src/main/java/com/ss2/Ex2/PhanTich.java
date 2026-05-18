package com.ss2.Ex2;

public class PhanTich {
//    Phần 1 - Phân tích logic
//    1. Sự khác nhau giữa POST và PUT
//    Tiêu chí	POST	PUT
//    Mục đích	Tạo tài nguyên mới	Cập nhật tài nguyên đã tồn tại
//    URL	Thường không cần ID	Thường chứa ID
//    Idempotent	Không	Có
//    Gửi nhiều lần	Có thể tạo nhiều dữ liệu trùng	Kết quả vẫn như nhau
//    Idempotent là gì?
//
//    Một HTTP method được gọi là idempotent nếu:
//
//    Gửi cùng một request nhiều lần thì kết quả trên server vẫn giống nhau.
//
//    Ví dụ với POST
//    POST /api/customers
//
//    Body:
//
//    {
//        "name": "Quynh",
//            "email": "quynh@gmail.com"
//    }
//
//    Nếu bấm gửi 3 lần:
//
//            → có thể tạo 3 khách hàng khác nhau.
//
//    POST không idempotent.
//
//    Ví dụ với PUT
//    PUT /api/customers/1
//
//    Body:
//
//    {
//        "name": "Quynh Updated",
//            "email": "quynh@gmail.com"
//    }
//
//    Gửi 10 lần:
//
//            → dữ liệu khách hàng id=1 vẫn như nhau.
//
//    PUT là idempotent.
//
//    2. Vì sao dùng POST cho cả tạo mới và cập nhật gây lỗi?
//
//    Trong code hiện tại:
//
//    @PostMapping
//    public ResponseEntity<Customer> createOrUpdateCustomer(...)
//
//    POST đang làm cả:
//
//    tạo mới
//    cập nhật
//    Lỗi logic nguy hiểm nằm ở đây
//    else {
//        customers.add(customer);
//        return new ResponseEntity<>(customer, HttpStatus.CREATED);
//    }
//
//    Nếu client gửi:
//
//    {
//        "id": 100,
//            "name": "A",
//            "email": "a@gmail.com"
//    }
//
//    nhưng id=100 không tồn tại:
//
//            → code lại add(customer)
//
//    → tạo bản ghi mới.
//
//    Hậu quả
//    1. Trùng dữ liệu
//
//    Người dùng bấm update nhiều lần:
//
//            → có thể sinh nhiều bản ghi.
//
//            2. Sai nghiệp vụ
//
//    PUT phải:
//
//    chỉ cập nhật
//    không tự tạo mới
//
//    Nhưng code hiện tại:
//
//    không tìm thấy -> tạo mới
//
//    → sai nguyên tắc REST API.
//
//    3. Client khó xử lý
//
//    Frontend/mobile không biết:
//
//    request này là create?
//    hay update?
//
//    vì đều dùng POST.


//API sau khi tách đúng chuẩn
//1. Tạo khách hàng
//POST /api/customers
//
//Body:
//
//{
//    "name": "Quynh",
//        "email": "quynh@gmail.com"
//}
//
//Kết quả:
//
//        201 CREATED
//2. Cập nhật khách hàng
//PUT /api/customers/1
//
//Body:
//
//{
//    "name": "Quynh Updated",
//        "email": "new@gmail.com"
//}
//
//Kết quả:
//
//        200 OK
//Nếu khách hàng không tồn tại
//PUT /api/customers/999
//
//        → trả về:
//
//        404 NOT FOUND
//
//
//
//
//RESTful chuẩn thường dùng
//Method	URL	Chức năng
//GET	/api/customers/1	lấy khách hàng
//POST	/api/customers	tạo khách hàng
//PUT	/api/customers/1	cập nhật khách hàng
//DELETE	/api/customers/1	xóa khách hàng
}
