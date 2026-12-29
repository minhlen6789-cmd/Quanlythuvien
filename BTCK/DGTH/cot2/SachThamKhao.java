package cot2;

// CỘT 2: Lớp SachThamKhao kế thừa từ Sach.
// Thành tiền: soLuong * donGia + thue.
public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
        this.thue = 0;
    }

    public SachThamKhao(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                        int namXuatBan, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public String getLoaiSach() {
        return "STK";
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Thue=%.0f | ThanhTien=%.0f",
                thue, tinhThanhTien());
    }
}
