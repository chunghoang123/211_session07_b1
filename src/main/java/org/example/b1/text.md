# Phân tích bài toán đo hiệu năng bằng AOP

## Vấn đề hiện tại

Code đang sử dụng `System.currentTimeMillis()` thủ công trong từng phương thức service để đo thời gian thực thi.

Điều này gây ra:

- Lặp mã (Code Duplication)
- Trộn lẫn logic nghiệp vụ và logging (Code Tangling)
- Khó bảo trì
- Khó mở rộng

## Nguyên tắc thiết kế bị vi phạm

### 1. Separation of Concerns (SoC)

Class service chỉ nên xử lý nghiệp vụ giao dịch, không nên chứa logic đo hiệu năng.

### 2. Single Responsibility Principle (SRP)

`TransactionService` đang có nhiều trách nhiệm:

- Xử lý thanh toán
- Đo thời gian thực thi
- In log

Một class chỉ nên có một lý do để thay đổi.

## Giải pháp

Sử dụng Spring AOP với `@Around Advice` để:

- Tự động đo thời gian chạy
- Tự động ghi log
- Tách biệt hoàn toàn logging khỏi business logic

Giúp code sạch hơn, dễ bảo trì và mở rộng.


pay