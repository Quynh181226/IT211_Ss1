package com.ss2.Ex1;

public class PhanTich {
//    Phần 1 - Phân tích logic
//
//    Vấn đề nằm ở dòng:
//
//            return products.toString();
//    Vì sao client không đọc được dữ liệu?
//
//    products là một List<Product>.
//
//    Khi gọi:
//
//            products.toString()
//
//    Java sẽ không tự chuyển danh sách này thành JSON, mà chỉ gọi phương thức toString() mặc định của ArrayList.
//
//    Kết quả trả về sẽ có dạng giống như:
//
//            [ProductController$Product@1a2b3c, ProductController$Product@4d5e6f]
//
//    Hoặc nếu class Product không override toString() thì nó sẽ trả về địa chỉ object trong bộ nhớ.
//
//    Đây KHÔNG phải JSON hợp lệ.
//
//    Client mong đợi gì?
//
//    Frontend/mobile thường mong đợi dữ liệu dạng JSON:
//
//            [
//    {
//        "id": "HP001",
//            "name": "Áo thun 'Code is Life'",
//            "price": 199000
//    }
//]
//
//    Nhưng API lại trả về chuỗi text bình thường (String) nên:
//
//    Client không parse được
//    JSON parser bị lỗi
//    Có thể nhận về text/plain
//    Hoặc nhận nội dung HTML lỗi nếu parse thất bại
//    Nguyên nhân gốc rễ
//
//    Nguyên nhân chính là:
//
//    Bạn đã trả về kiểu String thay vì trả về trực tiếp đối tượng Java (List<Product>).
//
//    Trong Spring Boot, khi dùng annotation:
//
//    @RestController
//
//    Spring sẽ tự động dùng Jackson để:
//
//    chuyển object Java → JSON
//    thiết lập Content-Type: application/json
//
//    NHƯNG chỉ khi bạn trả về object thật.
}
