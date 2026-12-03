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

    public void khoiTaoDuLieuMau() {
        ds.clear();
        ds.add(new SachGiaoKhoa("GK01", LocalDate.of(2024, 1, 10), 25000, 40, "Giao duc", "moi"));
        ds.add(new SachGiaoKhoa("GK02", LocalDate.of(2023, 8, 15), 30000, 20, "Giao duc", "cu"));
        ds.add(new SachGiaoKhoa("GK03", LocalDate.of(2024, 2, 20), 45000, 15, "Kim Dong", "moi"));
        ds.add(new SachThamKhao("TK01", LocalDate.of(2024, 3, 1), 120000, 10, "Bach Khoa", 10000));
        ds.add(new SachThamKhao("TK02", LocalDate.of(2024, 4, 12), 150000, 15, "KHKT", 15000));
        ds.add(new SachThamKhao("TK03", LocalDate.of(2023, 9, 25), 90000, 25, "Bach Khoa", 8000));
    }

    public Sach timTheoMa(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma.trim())) {
                return s;
            }
        }
        return null;
    }

    public void themMoi(Scanner sc) {
        System.out.println("Chon loai sach (1. Sach Giao Khoa | 2. Sach Tham Khao): ");
        int loai;
        try {
            loai = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Lua chon khong hop le!");
            return;
        }

        Sach s;
        if (loai == 1) {
            s = new SachGiaoKhoa();
        } else if (loai == 2) {
            s = new SachThamKhao();
        } else {
            System.out.println("Chi duoc chon 1 hoac 2!");
            return;
        }

        s.nhap(sc, true);
        if (timTheoMa(s.getMaSach()) != null) {
            System.out.println("Ma sach da ton tai, them that bai!");
            return;
        }
        s.tinhThanhTien();
        ds.add(s);
        System.out.println("Them thanh cong!");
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

    public void hienThiDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.println("\n--- DANH SACH SACH ---");
        for (Sach s : ds) {
            s.xuat();
        }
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

        System.out.println("\n--- THONG KE ---");
        System.out.printf("Sach Giao Khoa - Tong SL: %d | Tong thanh tien: %.0f VND%n", slGK, tongGK);
        System.out.printf("Sach Tham Khao - Tong SL: %d | Tong thanh tien: %.0f VND%n", slTK, tongTK);
        System.out.printf("Tong cong      - Tong SL: %d | Tong thanh tien: %.0f VND%n", slGK + slTK, tongGK + tongTK);
    }
}
