import java.time.LocalDate;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
        this.thue = 0;
    }

    public SachThamKhao(String maSach, LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan,
            double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
        tinhThanhTien();
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
        tinhThanhTien();
    }

    @Override
    public double tinhThanhTien() {
        thanhTien = soLuong * donGia + thue;
        return thanhTien;
    }

    @Override
    public void nhap(Scanner sc, boolean nhapMa) {
        super.nhap(sc, nhapMa);
        while (true) {
            System.out.print("Nhap thue: ");
            try {
                thue = Double.parseDouble(sc.nextLine().trim());
                if (thue >= 0) break;
                System.out.println("Thue khong duoc am!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
            }
        }
        tinhThanhTien();
    }

    @Override
    public void xuat() {
        System.out.print("[STK] ");
        super.xuat();
        System.out.printf(" | Thue: %.0f%n", thue);
    }
}
