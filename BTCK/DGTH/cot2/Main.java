package cot2;

import java.util.ArrayList;

// CỘT 2: Quản lý danh sách sách bằng ArrayList<Sach>, minh họa kế thừa, trừu tượng và đa hình.
public class Main {
    public static void main(String[] args) {
        System.out.println("COT 2: VAN DUNG CAC TINH CHAT OOP");

        // 4. Sử dụng ArrayList<Sach> để quản lý đa hình các loại sách
        ArrayList<Sach> dsSach = new ArrayList<>();

        dsSach.add(new SachGiaoKhoa("SGK01", "Toan 12", "Bo GD&DT", "NXB Giao Duc", 2024, 25000, 10, "moi"));
        dsSach.add(new SachGiaoKhoa("SGK02", "Vat Ly 12", "Bo GD&DT", "NXB Giao Duc", 2022, 22000, 8, "cu"));
        dsSach.add(new SachThamKhao("STK01", "Lap trinh Huong Doi Tuong", "Le Van C", "NXB DHQG", 2023, 120000, 5, 15000));
        dsSach.add(new SachThamKhao("STK02", "Giai tich nang cao", "Pham Thi D", "NXB Khoa Hoc", 2021, 95000, 4, 10000));

        // 5. In thông tin tất cả sách bằng đa hình (gọi toString() của từng lớp con)
        System.out.println("\nDanh sach tat ca sach (Da hinh):");
        double tongTienTatCa = 0;
        double tongTienSGK = 0;
        double tongTienSTK = 0;

        for (Sach s : dsSach) {
            System.out.println(s); // Đa hình động (Dynamic Binding)
            double thanhTien = s.tinhThanhTien(); // Gọi đúng tinhThanhTien() của SGK hoặc STK
            tongTienTatCa += thanhTien;
            if (s instanceof SachGiaoKhoa) {
                tongTienSGK += thanhTien;
            } else if (s instanceof SachThamKhao) {
                tongTienSTK += thanhTien;
            }
        }

        // In thông tin riêng từng loại sách
        System.out.println("\nThong tin Sach Giao Khoa:");
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                System.out.println(s);
            }
        }

        System.out.println("\nThong tin Sach Tham Khao:");
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                System.out.println(s);
            }
        }

        // Thống kê tổng tiền
        System.out.println("\nThong ke tong tien:");
        System.out.printf("Tong tien Sach Giao Khoa : %,.0f VND%n", tongTienSGK);
        System.out.printf("Tong tien Sach Tham Khao : %,.0f VND%n", tongTienSTK);
        System.out.printf("Tong tien tat ca sach    : %,.0f VND%n", tongTienTatCa);

        // Minh họa Overloading (giảm giá 10%)
        Sach mau = dsSach.get(0);
        System.out.printf("%nMinh hoa Overloading - %s giam 10%% con: %,.0f VND%n",
                mau.getTenSach(), mau.tinhThanhTien(10));
    }
}
