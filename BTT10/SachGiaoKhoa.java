import java.time.LocalDate;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
        this.tinhTrang = "moi";
    }

    public SachGiaoKhoa(String maSach, LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan,
            String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
        tinhThanhTien();
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
        tinhThanhTien();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang != null && tinhTrang.equalsIgnoreCase("moi")) {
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
                tinhTrang = "moi";
                break;
            } else if (s.equalsIgnoreCase("cu") || s.equals("2")) {
                tinhTrang = "cu";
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
        System.out.println(" | Tinh trang: " + tinhTrang);
    }
}
