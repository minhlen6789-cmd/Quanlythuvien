package cot3;

// Ngoại lệ phát sinh khi dữ liệu đầu vào không hợp lệ
// (ví dụ: năm xuất bản không hợp lệ, số lượng <= 0, đơn giá <= 0, tình trạng sai...).
public class DuLieuKhongHopLeException extends Exception {
    public DuLieuKhongHopLeException(String message) {
        super(message);
    }
}
