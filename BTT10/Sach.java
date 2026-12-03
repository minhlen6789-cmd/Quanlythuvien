import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    protected String maSach;
    protected LocalDate ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    protected double thanhTien;

    protected static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Sach() {
        this.ngayNhap = LocalDate.now();
    }

    public Sach(String maSach, LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public LocalDate getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(LocalDate ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
        tinhThanhTien();
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
        tinhThanhTien();
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    @Override
    public abstract double tinhThanhTien();

    public void nhap(Scanner sc, boolean nhapMa) {
        if (nhapMa) {
            do {
                System.out.print("Nhap ma sach: ");
                maSach = sc.nextLine().trim();
            } while (maSach.isEmpty());
        }

        while (true) {
            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
            try {
                ngayNhap = LocalDate.parse(sc.nextLine().trim(), fmt);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Sai dinh dang ngay, nhap lai!");
            }
        }

        while (true) {
            System.out.print("Nhap don gia: ");
            try {
                donGia = Double.parseDouble(sc.nextLine().trim());
                if (donGia >= 0) break;
                System.out.println("Don gia khong duoc am!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
            }
        }

        while (true) {
            System.out.print("Nhap so luong: ");
            try {
                soLuong = Integer.parseInt(sc.nextLine().trim());
                if (soLuong >= 0) break;
                System.out.println("So luong khong duoc am!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }

        do {
            System.out.print("Nhap nha xuat ban: ");
            nhaXuatBan = sc.nextLine().trim();
        } while (nhaXuatBan.isEmpty());
    }

    public void xuat() {
        tinhThanhTien();
        String ngay = (ngayNhap != null) ? ngayNhap.format(fmt) : "";
        System.out.printf("Ma: %-6s | Ngay: %-10s | Gia: %-8.0f | SL: %-3d | NXB: %-18s | Thanh tien: %.0f VND",
                maSach, ngay, donGia, soLuong, nhaXuatBan, thanhTien);
    }
}
