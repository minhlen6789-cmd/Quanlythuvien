import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static String nhapChuoiKhongRong(Scanner sc, String thongBao) {
        String s;
        do {
            System.out.print(thongBao);
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    private static LocalDate nhapNgay(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return LocalDate.parse(sc.nextLine().trim(), Sach.fmt);
            } catch (DateTimeParseException e) {
                System.out.println("Sai dinh dang ngay (dd/MM/yyyy), nhap lai!");
            }
        }
    }

    private static double nhapSoThucKhongAm(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                double val = Double.parseDouble(sc.nextLine().trim());
                if (val >= 0)
                    return val;
                System.out.println("Gia tri khong duoc am!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
            }
        }
    }

    private static int nhapSoNguyenKhongAm(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                if (val >= 0)
                    return val;
                System.out.println("Gia tri khong duoc am!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }

    private static String nhapTinhTrang(Scanner sc) {
        while (true) {
            System.out.print("Nhap tinh trang (moi / cu): ");
            String s = sc.nextLine().trim();
            if (s.equalsIgnoreCase("moi") || s.equals("1"))
                return "moi";
            if (s.equalsIgnoreCase("cu") || s.equals("2"))
                return "cu";
            System.out.println("Chi nhap 'moi' hoac 'cu'!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach thuVien = new DSSach();
        thuVien.khoiTaoDuLieuMau();

        int chon = -1;
        do {
            System.out.println("\n QUAN LY SACH TRONG THU VIEN");
            System.out.println("1. Hien thi danh sach sach");
            System.out.println("2. Them sach tu doi tuong Sach tao san");
            System.out.println("3. Them Sach Tham Khao tu thong tin + thue");
            System.out.println("4. Them Sach Giao Khoa tu thong tin + tinh trang");
            System.out.println("5. Tinh tong tien tat ca cac cuon sach trong thu vien");
            System.out.println("6. Thong ke theo loai sach");
            System.out.println("7. Cap nhat sach theo ma");
            System.out.println("8. Xoa sach theo ma");
            System.out.println("9. Khoi tao lai du lieu mau");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 0 den 9!");
                continue;
            }

            switch (chon) {
                case 1:
                    thuVien.hienThiDanhSach();
                    break;
                case 2: {
                    System.out.print("Chon loai sach tao san (1. Sach Giao Khoa | 2. Sach Tham Khao): ");
                    int loai;
                    try {
                        loai = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Lua chon khong hop le!");
                        break;
                    }
                    Sach sach;
                    if (loai == 1) {
                        sach = new SachGiaoKhoa();
                    } else if (loai == 2) {
                        sach = new SachThamKhao();
                    } else {
                        System.out.println("Chi duoc chon 1 hoac 2!");
                        break;
                    }
                    sach.nhap(sc, true);
                    if (thuVien.themSach(sach)) {
                        System.out.println("Them sach thanh cong!");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Nhap thong tin Sach Tham Khao");
                    String ma = nhapChuoiKhongRong(sc, "Nhap ma sach: ");
                    LocalDate ngay = nhapNgay(sc, "Nhap ngay nhap (dd/MM/yyyy): ");
                    double donGia = nhapSoThucKhongAm(sc, "Nhap don gia: ");
                    int soLuong = nhapSoNguyenKhongAm(sc, "Nhap so luong: ");
                    String nxb = nhapChuoiKhongRong(sc, "Nhap nha xuat ban: ");
                    double thue = nhapSoThucKhongAm(sc, "Nhap thue: ");

                    if (thuVien.themSach(ma, ngay, donGia, soLuong, nxb, thue)) {
                        System.out.println("Them Sach Tham Khao thanh cong!");
                    }
                    break;
                }
                case 4: {
                    System.out.println(" Nhap thong tin Sach Giao Khoa");
                    String ma = nhapChuoiKhongRong(sc, "Nhap ma sach: ");
                    LocalDate ngay = nhapNgay(sc, "Nhap ngay nhap (dd/MM/yyyy): ");
                    double donGia = nhapSoThucKhongAm(sc, "Nhap don gia: ");
                    int soLuong = nhapSoNguyenKhongAm(sc, "Nhap so luong: ");
                    String nxb = nhapChuoiKhongRong(sc, "Nhap nha xuat ban: ");
                    String tinhTrang = nhapTinhTrang(sc);

                    if (thuVien.themSach(ma, ngay, donGia, soLuong, nxb, tinhTrang)) {
                        System.out.println("Them Sach Giao Khoa thanh cong!");
                    }
                    break;
                }
                case 5: {
                    double tongTien = thuVien.tinhTongTienTatCaSach();
                    System.out.printf("Tong tien cua tat ca cac cuon sach trong thu vien: %.0f VND%n", tongTien);
                    break;
                }
                case 6:
                    thuVien.thongKeTheoLoai();
                    break;
                case 7:
                    thuVien.capNhat(sc);
                    break;
                case 8:
                    thuVien.xoa(sc);
                    break;
                case 9:
                    thuVien.khoiTaoDuLieuMau();
                    System.out.println("Da nap lai du lieu mau.");
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh.");
                    break;
                default:
                    System.out.println("Chon sai, vui long chon tu 0 den 9!");
            }
        } while (chon != 0);

        sc.close();
    }
}
