package cot3;

// Ngoại lệ phát sinh khi thêm sách có mã đã tồn tại trong danh sách.
public class TrungMaSachException extends Exception {
    public TrungMaSachException(String message) {
        super(message);
    }
}
