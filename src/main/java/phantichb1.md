Phần 1 – Phân tích logic (rút gọn nhưng đủ ý)
1. Nguyên nhân dữ liệu sai lệch

Luồng thực thi:

Lấy Order → set "PAID" → Hibernate có thể flush/update xuống DB sớm
Exception xảy ra trước khi trừ tiền Wallet
Không có rollback → thay đổi không bị hoàn tác
session.close() → trạng thái "PAID" đã bị lưu

Kết quả: Đơn hàng đã PAID nhưng ví chưa bị trừ tiền

2. Nguyên nhân cốt lõi

Không sử dụng Transaction → các thao tác bị tách rời
Vi phạm Atomicity (ACID): không đảm bảo “all-or-nothing”

3. Thiếu các lệnh quan trọng trong Transaction
   beginTransaction() → bắt đầu giao dịch
   commit() → xác nhận khi mọi thứ thành công
   rollback() → hoàn tác khi có lỗi
   Kết luận ngắn

Do không có Transaction nên update Order có thể được ghi xuống DB trước khi lỗi xảy ra, trong khi Wallet chưa xử lý → dẫn đến dữ liệu không nhất quán.