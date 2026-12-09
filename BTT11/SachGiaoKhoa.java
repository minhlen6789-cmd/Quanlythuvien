import java.time.LocalDate;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrangMoiCu;

    public SachGiaoKhoa() {
        super();
        this.tinhTrangMoiCu = "moi";
    }

    public SachGiaoKhoa(String maSach, LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan,
            String tinhTrangMoiCu) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrangMoiCu = tinhTrangMoiCu;
        tinhThanhTien();
    }

    public String getTinhTrangMoiCu() {
        return tinhTrangMoiCu;
    }

    public void setTinhTrangMoiCu(String tinhTrangMoiCu) {
        this.tinhTrangMoiCu = tinhTrangMoiCu;
        tinhThanhTien();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrangMoiCu != null && tinhTrangMoiCu.equalsIgnoreCase("moi")) {
            thanhTien = soLuong * donGia;
        } else {
            thanhTien = soLuong * donGia * 0.5;
        }
        return thanhTien;
    }

    @Override
    public void nhap(Scanner sc, boolean nhapMa) {
        super.nhap(sc, nhapMa);
        while (true) {
            System.out.print("Nhap tinh trang (moi / cu): ");
            String s = sc.nextLine().trim();
            if (s.equalsIgnoreCase("moi") || s.equals("1")) {
                tinhTrangMoiCu = "moi";
                break;
            } else if (s.equalsIgnoreCase("cu") || s.equals("2")) {
                tinhTrangMoiCu = "cu";
                break;
            }
            System.out.println("Chi nhap 'moi' hoac 'cu'!");
        }
        tinhThanhTien();
    }

    @Override
    public void xuat() {
        System.out.print("[SGK] ");
        super.xuat();
        System.out.println(" | Tinh trang: " + tinhTrangMoiCu);
    }
}
