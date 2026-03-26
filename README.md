# Commandline chạy dự án
javac src/main/java/flinters/codingchallenge/*.java; java -cp src/main/java flinters.codingchallenge.Main

# Xử lý dữ liệu 

### Xử lí file dữ liệu ~1GB
Do file có dung lượng lớn (~1GB), không thể load toàn bộ dữ liệu xong mới chạy để tính toán, nên em
sử dụng `BufferedReader` để tiết kiệm RAM và tránh OOM

### Dùng mảng tính toán
Em có xem file csv và thấy dữ liệu cột `campaign_id`, thì chỉ nằm trong khoảng từ CMP001-CMP050

### Bỏ qua dòng dữ liệu lỗi
Các dòng không hợp lệ sẽ bị bỏ qua thay vì làm dừng chương trình.