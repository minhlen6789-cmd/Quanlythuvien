import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> ds;

    public DSSach() {
        ds = new ArrayList<>();
    }

    public ArrayList<Sach> getDs() {
        return ds;
    }

    public Sach timTheoMa(String ma) {
        if (ma == null)
            return null;
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma.trim())) {
                return s;
            }
        }
        return null;
    }

    public boolean themSach(Sach sach) {
        if (sach == null || sach.getMaSach() == null || sach.getMaSach().trim().isEmpty()) {
            System.out.println("Doi tuong sach khong hop le!");
            return false;
        }
        if (timTheoMa(sach.getMaSach()) != null) {
            System.out.println("Ma sach '" + sach.getMaSach() + "' da ton tai, them that bai!");
            return false;
        }
        sach.tinhThanhTien();
        ds.add(sach);
        return true;
    }

    public boolean themSach(String maSach, LocalDate ngayNhap, double donGia, int soLuong,
            String nhaXuatBan, double thue) {
        SachThamKhao stk = new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        return themSach(stk);
    }

    public boolean themSach(String maSach, LocalDate ngayNhap, double donGia, int soLuong,
            String nhaXuatBan, String tinhTrangMoiCu) {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrangMoiCu);
        return themSach(sgk);
    }

    public void khoiTaoDuLieuMau() {
        ds.clear();

        themSach(new SachGiaoKhoa("GK01", LocalDate.of(2024, 1, 10), 25000, 40, "Giao duc", "moi"));
        themSach("GK02", LocalDate.of(2023, 8, 15), 30000, 20, "Giao duc", "cu");
        themSach("GK03", LocalDate.of(2024, 2, 20), 45000, 15, "Kim Dong", "moi");
        themSach(new SachThamKhao("TK01", LocalDate.of(2024, 3, 1), 120000, 10, "Bach Khoa", 10000));
        themSach("TK02", LocalDate.of(2024, 4, 12), 150000, 15, "KHKT", 15000);
        themSach("TK03", LocalDate.of(2023, 9, 25), 90000, 25, "Bach Khoa", 8000);
    }

    public double tinhTongTienTatCaSach() {
        double tongTien = 0;
        for (Sach s : ds) {
            tongTien += s.tinhThanhTien();
        }
        return tongTien;
    }

    public void hienThiDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.println("\n--- DANH SACH SACH TRONG THU VIEN ---");
        for (Sach s : ds) {
            s.xuat();
        }
    }

    public void xoa(Scanner sc) {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine().trim();
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equalsIgnoreCase(ma)) {
                ds.remove(i);
                System.out.println("Da xoa sach co ma " + ma);
                return;
            }
        }
        System.out.println("Khong tim thay ma sach " + ma);
    }

    public void capNhat(Scanner sc) {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.print("Nhap ma sach can sua: ");
        String ma = sc.nextLine().trim();
        Sach s = timTheoMa(ma);
        if (s == null) {
            System.out.println("Khong tim thay ma sach " + ma);
            return;
        }
        System.out.println("Thong tin cu:");
        s.xuat();
        System.out.println("Nhap thong tin moi:");
        s.nhap(sc, false);
        System.out.println("Cap nhat thanh cong!");
    }

    public void thongKeTheoLoai() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        int slGK = 0, slTK = 0;
        double tongGK = 0, tongTK = 0;

        for (Sach s : ds) {
            double tt = s.tinhThanhTien();
            if (s instanceof SachGiaoKhoa) {
                slGK += s.getSoLuong();
                tongGK += tt;
            } else if (s instanceof SachThamKhao) {
                slTK += s.getSoLuong();
                tongTK += tt;
            }
        }

        System.out.println("\n THONG KE THEO LOAI ");
        System.out.printf("Sach Giao Khoa - Tong SL: %d | Tong thanh tien: %.0f VND%n", slGK, tongGK);
        System.out.printf("Sach Tham Khao - Tong SL: %d | Tong thanh tien: %.0f VND%n", slTK, tongTK);
        System.out.printf("Tong cong      - Tong SL: %d | Tong thanh tien: %.0f VND%n", slGK + slTK,
                tinhTongTienTatCaSach());
    }
}
