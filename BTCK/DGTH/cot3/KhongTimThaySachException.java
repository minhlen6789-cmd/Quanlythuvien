package cot3;

// Ngoại lệ phát sinh khi không tìm thấy sách theo mã hoặc tiêu chí tìm kiếm.
public class KhongTimThaySachException extends Exception {
    public KhongTimThaySachException(String message) {
        super(message);
    }
}
