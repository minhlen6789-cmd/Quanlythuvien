package cot3;

import java.util.List;

// CỘT 3: Demo quản lý danh sách sách bằng DSSach và xử lý ngoại lệ (try-catch, throw, throws).
public class Main {
    public static void main(String[] args) {
        System.out.println("COT 3: QUAN LY DANH SACH VA XU LY NGOAI LE");
        DSSach ds = new DSSach();

        // 1. Thêm dữ liệu hợp lệ
        try {
            ds.themSach(new SachGiaoKhoa("SGK01", "Toan 12", "Bo GD&DT", "NXB Giao Duc", 2024, 25000, 10, "moi"));
            ds.themSach(new SachGiaoKhoa("SGK02", "Ngu Van 12", "Bo GD&DT", "NXB Giao Duc", 2022, 20000, 6, "cu"));
            ds.themSach(new SachGiaoKhoa("SGK03", "Tieng Anh 12", "Nguyen Van E", "NXB Dai Hoc", 2023, 35000, 5, "moi"));
            ds.themSach(new SachThamKhao("STK01", "Lap trinh Java OOP", "Le Van C", "NXB DHQG", 2024, 120000, 4, 12000));
            ds.themSach(new SachThamKhao("STK02", "Giai thuat nang cao", "Tran Thi D", "NXB Khoa Hoc", 2021, 100000, 3, 8000));
        } catch (DuLieuKhongHopLeException | TrungMaSachException e) {
            System.out.println("Loi khi them sach: " + e.getMessage());
        }

        System.out.println("\nDanh sach sach ban dau:");
        ds.hienThiDanhSach();

        // 2. Thống kê tổng tiền
        System.out.println();
        ds.thongKeTongTien();

        // 3. Tính trung bình đơn giá sách tham khảo
        try {
            double tb = ds.tinhTrungBinhDonGiaSTK();
            System.out.printf("%nTrung binh don gia Sach Tham Khao: %,.0f VND%n", tb);
        } catch (KhongTimThaySachException e) {
            System.out.println("Loi: " + e.getMessage());
        }

        // 4. Xuất sách giáo khoa theo nhà xuất bản
        System.out.println("\nSach giao khoa cua 'NXB Giao Duc':");
        try {
            List<SachGiaoKhoa> sgkList = ds.xuatSGKTheoNXB("NXB Giao Duc");
            for (SachGiaoKhoa sgk : sgkList) {
                System.out.println(sgk);
            }
        } catch (KhongTimThaySachException e) {
            System.out.println("Loi: " + e.getMessage());
        }

        // 5. Sửa và xóa sách
        System.out.println("\nSua sach SGK02 va xoa STK02:");
        try {
            ds.suaSach("SGK02", "Ngu Van 12 (Tai ban)", "Bo GD&DT", "NXB Giao Duc", 2024, 24000, 12);
            ds.xoaSach("STK02");
            ds.hienThiDanhSach();
        } catch (KhongTimThaySachException | DuLieuKhongHopLeException e) {
            System.out.println("Loi cap nhat/xoa: " + e.getMessage());
        }

        // 6. Kiểm thử phát sinh và bắt ngoại lệ
        System.out.println("\nKiem thu xu ly ngoai le:");

        // 6a. Năm xuất bản không hợp lệ
        try {
            ds.themSach(new SachGiaoKhoa("SGK99", "Sach Loi Nam", "Tac Gia", "NXB", 1800, 20000, 5, "moi"));
        } catch (DuLieuKhongHopLeException | TrungMaSachException e) {
            System.out.println("[Bat duoc ngoai le Nam XB] " + e.getMessage());
        }

        // 6b. Số lượng không hợp lệ
        try {
            ds.themSach(new SachThamKhao("STK99", "Sach Loi SL", "Tac Gia", "NXB", 2023, 50000, -3, 5000));
        } catch (DuLieuKhongHopLeException | TrungMaSachException e) {
            System.out.println("[Bat duoc ngoai le So luong] " + e.getMessage());
        }

        // 6c. Trùng mã sách
        try {
            ds.themSach(new SachGiaoKhoa("SGK01", "Sach Trung Ma", "Tac Gia", "NXB", 2023, 30000, 2, "moi"));
        } catch (DuLieuKhongHopLeException | TrungMaSachException e) {
            System.out.println("[Bat duoc ngoai le Trung ma] " + e.getMessage());
        }

        // 6d. Không tìm thấy sách
        try {
            ds.timKiemTheoMa("KHONG_TON_TAI");
        } catch (KhongTimThaySachException e) {
            System.out.println("[Bat duoc ngoai le Khong tim thay] " + e.getMessage());
        }
    }
}
