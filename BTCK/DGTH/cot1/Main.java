package cot1;

// CỘT 1: Chương trình chính tạo đối tượng Sach và hiển thị thông tin.
public class Main {
    public static void main(String[] args) {
        System.out.println("COT 1: XAY DUNG LOP VA DOI TUONG");

        // Tạo đối tượng bằng constructor đầy đủ tham số
        Sach s1 = new Sach("S001", "Lap trinh Java co ban", "Nguyen Van A",
                "NXB Giao Duc", 2024, 85000, 10);

        // Tạo đối tượng bằng constructor mặc định và gán giá trị qua setter
        Sach s2 = new Sach();
        s2.setMaSach("S002");
        s2.setTenSach("Cau truc du lieu va Giai thuat");
        s2.setTacGia("Tran Thi B");
        s2.setNhaXuatBan("NXB Khoa Hoc Ky Thuat");
        s2.setNamXuatBan(2020);
        s2.setDonGia(120000);
        s2.setSoLuong(5);

        // Hiển thị thông tin đối tượng
        System.out.println("\nThong tin cac quyen sach:");
        s1.hienThiThongTin();
        s2.hienThiThongTin();

        // Minh họa tính đóng gói: truy xuất và cập nhật qua getter/setter
        System.out.println("\nCap nhat so luong cho sach " + s1.getMaSach() + ":");
        s1.setSoLuong(15);
        System.out.println("Ten sach: " + s1.getTenSach());
        System.out.println("Thanh tien moi: " + String.format("%,.0f VND", s1.tinhThanhTien()));

        // Kiểm tra tính bảo vệ dữ liệu của setter
        System.out.println("\nKiem tra tinh dong goi (nhap du lieu am):");
        s2.setDonGia(-50000);
        s2.hienThiThongTin();
    }
}
