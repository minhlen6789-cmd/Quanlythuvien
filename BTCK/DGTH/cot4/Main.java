package cot4;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

// CỘT 4: Chương trình quản lý thư viện hoàn chỉnh với Menu tương tác và đọc/ghi file SACH.TXT.
public class Main {
    private static final String TEN_FILE = "SACH.TXT";
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DSSach ds = new DSSach();

        // Tự động đọc dữ liệu từ SACH.TXT nếu file đã tồn tại
        try {
            ds.docFile(TEN_FILE);
        } catch (IOException e) {
            System.out.println("Thong bao: Chua co file " + TEN_FILE + " (khoi tao danh sach trong).");
        }

        int chon;
        do {
            hienThiMenu();
            chon = nhapSoNguyen("Chon chuc nang (0-11): ");

            switch (chon) {
                case 1:
                    themSachMoi(ds);
                    break;
                case 2:
                    System.out.println("\nDANH SACH SACH");
                    ds.hienThiDanhSach();
                    break;
                case 3:
                    suaThongTinSach(ds);
                    break;
                case 4:
                    xoaSachTheoMa(ds);
                    break;
                case 5:
                    timKiemTheoMa(ds);
                    break;
                case 6:
                    timKiemTheoTen(ds);
                    break;
                case 7:
                    ds.thongKe();
                    break;
                case 8:
                    xuatSGKTheoNXB(ds);
                    break;
                case 9:
                    ds.sapXepTheoDonGiaTangDan();
                    System.out.println("Da sap xep danh sach theo don gia tang dan:");
                    ds.hienThiDanhSach();
                    break;
                case 10:
                    try {
                        ds.ghiFile(TEN_FILE);
                        System.out.println("Ghi du lieu vao file " + TEN_FILE + " thanh cong!");
                    } catch (IOException e) {
                        System.out.println("Loi khi ghi file: " + e.getMessage());
                    }
                    break;
                case 11:
                    try {
                        ds.docFile(TEN_FILE);
                        System.out.println("Danh sach sau khi doc file:");
                        ds.hienThiDanhSach();
                    } catch (IOException e) {
                        System.out.println("Loi khi doc file: " + e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Cam on da su dung chuong trinh Quan Ly Thu Vien!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le! Vui long chon tu 0 den 11.");
            }
        } while (chon != 0);

        sc.close();
    }

    private static void hienThiMenu() {
        System.out.println("\nQUAN LY THU VIEN (COT 4)");
        System.out.println(" 1. Them sach moi (SGK / STK)");
        System.out.println(" 2. Hien thi danh sach sach");
        System.out.println(" 3. Sua thong tin sach theo ma");
        System.out.println(" 4. Xoa sach theo ma");
        System.out.println(" 5. Tim kiem sach theo ma");
        System.out.println(" 6. Tim kiem sach theo ten");
        System.out.println(" 7. Thong ke tong tien & TB don gia STK");
        System.out.println(" 8. Xuat Sach Giao Khoa theo Nha Xuat Ban");
        System.out.println(" 9. Sap xep sach theo don gia tang dan");
        System.out.println("10. Ghi danh sach vao file " + TEN_FILE);
        System.out.println("11. Doc danh sach tu file " + TEN_FILE + " (co kiem tra du lieu)");
        System.out.println(" 0. Thoat chuong trinh");
    }

    private static void themSachMoi(DSSach ds) {
        System.out.println("\nTHEM SACH MOI");
        int loai = nhapSoNguyen("Chon loai sach (1: Sach Giao Khoa, 2: Sach Tham Khao): ");
        if (loai != 1 && loai != 2) {
            System.out.println("Loai sach khong hop le!");
            return;
        }

        String ma = nhapChuoi("Nhap ma sach: ");
        String ten = nhapChuoi("Nhap ten sach: ");
        String tacGia = nhapChuoi("Nhap tac gia: ");
        String nxb = nhapChuoi("Nhap nha xuat ban: ");
        int namXB = nhapSoNguyen("Nhap nam xuat ban: ");
        double donGia = nhapSoThuc("Nhap don gia: ");
        int soLuong = nhapSoNguyen("Nhap so luong: ");

        try {
            Sach sach;
            if (loai == 1) {
                String tinhTrang = nhapChuoi("Nhap tinh trang (moi/cu): ");
                sach = new SachGiaoKhoa(ma, ten, tacGia, nxb, namXB, donGia, soLuong, tinhTrang);
            } else {
                double thue = nhapSoThuc("Nhap tien thue: ");
                sach = new SachThamKhao(ma, ten, tacGia, nxb, namXB, donGia, soLuong, thue);
            }
            ds.themSach(sach);
            System.out.println("Them sach thanh cong!");
        } catch (DuLieuKhongHopLeException | TrungMaSachException e) {
            System.out.println("Khong the them sach: " + e.getMessage());
        }
    }

    private static void suaThongTinSach(DSSach ds) {
        System.out.println("\nSUA THONG TIN SACH");
        String ma = nhapChuoi("Nhap ma sach can sua: ");
        try {
            Sach hienTai = ds.timKiemTheoMa(ma);
            System.out.println("Thong tin hien tai: " + hienTai);

            String tenMoi = nhapChuoi("Nhap ten moi: ");
            String tacGiaMoi = nhapChuoi("Nhap tac gia moi: ");
            String nxbMoi = nhapChuoi("Nhap nha xuat ban moi: ");
            int namXBMoi = nhapSoNguyen("Nhap nam xuat ban moi: ");
            double donGiaMoi = nhapSoThuc("Nhap don gia moi: ");
            int soLuongMoi = nhapSoNguyen("Nhap so luong moi: ");

            String thuocTinhRieng;
            if (hienTai instanceof SachGiaoKhoa) {
                thuocTinhRieng = nhapChuoi("Nhap tinh trang moi (moi/cu): ");
            } else {
                thuocTinhRieng = String.valueOf(nhapSoThuc("Nhap tien thue moi: "));
            }

            ds.suaSach(ma, tenMoi, tacGiaMoi, nxbMoi, namXBMoi, donGiaMoi, soLuongMoi, thuocTinhRieng);
            System.out.println("Cap nhat thong tin sach thanh cong!");
        } catch (KhongTimThaySachException | DuLieuKhongHopLeException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void xoaSachTheoMa(DSSach ds) {
        System.out.println("\nXOA SACH");
        String ma = nhapChuoi("Nhap ma sach can xoa: ");
        try {
            ds.xoaSach(ma);
            System.out.println("Da xoa sach co ma: " + ma);
        } catch (KhongTimThaySachException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void timKiemTheoMa(DSSach ds) {
        String ma = nhapChuoi("Nhap ma sach can tim: ");
        try {
            Sach s = ds.timKiemTheoMa(ma);
            System.out.println("Tim thay: " + s);
        } catch (KhongTimThaySachException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void timKiemTheoTen(DSSach ds) {
        String tuKhoa = nhapChuoi("Nhap ten sach can tim: ");
        try {
            List<Sach> ketQua = ds.timKiemTheoTen(tuKhoa);
            System.out.println("Tim thay " + ketQua.size() + " ket qua:");
            for (Sach s : ketQua) {
                System.out.println("  " + s);
            }
        } catch (KhongTimThaySachException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void xuatSGKTheoNXB(DSSach ds) {
        String nxb = nhapChuoi("Nhap ten Nha Xuat Ban: ");
        try {
            List<SachGiaoKhoa> ketQua = ds.xuatSGKTheoNXB(nxb);
            System.out.println("Danh sach Sach Giao Khoa cua '" + nxb + "':");
            for (SachGiaoKhoa sgk : ketQua) {
                System.out.println("  " + sgk);
            }
        } catch (KhongTimThaySachException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Các hàm nhập liệu an toàn tránh crash khi người dùng nhập sai kiểu dữ liệu
    private static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine().trim();
    }

    private static int nhapSoNguyen(String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap mot so nguyen hop le!");
            }
        }
    }

    private static double nhapSoThuc(String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap mot so thuc hop le!");
            }
        }
    }
}
