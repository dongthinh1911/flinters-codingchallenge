# Command Line to Run the Project
javac src/main/java/flinters/codingchallenge/*.java; java -cp src/main/java flinters.codingchallenge.Main

# Data Processing

### Handling Large Data File (~1GB)
Since the file is large (~1GB), it is not feasible to load the entire dataset into memory before processing. Therefore, `BufferedReader` is used to reduce memory usage and avoid OutOfMemory (OOM) errors.

### Using Array for Computation
After inspecting the CSV file, it was observed that the `campaign_id` values range only from CMP001 to CMP050. Therefore, an array is used for efficient computation.

### Skipping Invalid Rows
Invalid rows are skipped instead of stopping the program execution.

---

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