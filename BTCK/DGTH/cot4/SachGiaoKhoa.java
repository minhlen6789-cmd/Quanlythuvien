package cot4;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                        int namXuatBan, double donGia, int soLuong, String tinhTrang)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) throws DuLieuKhongHopLeException {
        if (tinhTrang == null || (!tinhTrang.trim().equalsIgnoreCase("moi")
                && !tinhTrang.trim().equalsIgnoreCase("cu"))) {
            throw new DuLieuKhongHopLeException("Tinh trang sach giao khoa chi duoc la 'moi' hoac 'cu'!");
        }
        this.tinhTrang = tinhTrang.trim().toLowerCase();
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
    public String toFileString() {
        return String.format("SGK|%s|%s|%s|%s|%d|%.0f|%d|%s",
                getMaSach(), getTenSach(), getTacGia(), getNhaXuatBan(),
                getNamXuatBan(), getDonGia(), getSoLuong(), tinhTrang);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | TinhTrang=%-4s | ThanhTien=%11.0f",
                tinhTrang, tinhThanhTien());
    }
}
