import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();
        ql.khoiTaoDuLieuMau();

        int chon = -1;
        do {
            System.out.println("\n===== QUAN LY THU VIEN =====");
            System.out.println("1. Hien thi danh sach sach");
            System.out.println("2. Them moi sach");
            System.out.println("3. Cap nhat sach theo ma");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Thong ke theo loai sach");
            System.out.println("6. Khoi tao lai du lieu mau");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Nhap so tu 0 den 6!");
                continue;
            }

            switch (chon) {
                case 1:
                    ql.hienThiDanhSach();
                    break;
                case 2:
                    ql.themMoi(sc);
                    break;
                case 3:
                    ql.capNhat(sc);
                    break;
                case 4:
                    ql.xoa(sc);
                    break;
                case 5:
                    ql.thongKeTheoLoai();
                    break;
                case 6:
                    ql.khoiTaoDuLieuMau();
                    System.out.println("Da nap lai du lieu mau.");
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh.");
                    break;
                default:
                    System.out.println("Chon sai, vui long chon tu 0 den 6!");
            }
        } while (chon != 0);

        sc.close();
    }
}
