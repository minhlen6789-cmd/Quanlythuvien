package cot2;

// CỘT 2: Lớp SachGiaoKhoa kế thừa từ Sach.
// Thành tiền: nếu tình trạng "moi" = soLuong * donGia; nếu "cu" = soLuong * donGia * 0.5.
public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
        super();
        this.tinhTrang = "moi";
    }

    public SachGiaoKhoa(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                        int namXuatBan, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public String getLoaiSach() {
        return "SGK";
    }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | TinhTrang=%s | ThanhTien=%.0f",
                tinhTrang, tinhThanhTien());
    }
}
