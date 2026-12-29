package cot4;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                        int namXuatBan, double donGia, int soLuong, double thue)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) throws DuLieuKhongHopLeException {
        if (thue < 0) {
            throw new DuLieuKhongHopLeException("Thue khong duoc am!");
        }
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
    public String toFileString() {
        return String.format("STK|%s|%s|%s|%s|%d|%.0f|%d|%.0f",
                getMaSach(), getTenSach(), getTacGia(), getNhaXuatBan(),
                getNamXuatBan(), getDonGia(), getSoLuong(), thue);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Thue=%8.0f | ThanhTien=%11.0f",
                thue, tinhThanhTien());
    }
}
