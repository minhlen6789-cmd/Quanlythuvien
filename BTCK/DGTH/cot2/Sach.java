package cot2;

// CỘT 2: Lớp trừu tượng Sach cài đặt interface ITinhTien.
// Minh họa tính trừu tượng (abstract class), đóng gói (private) và nạp chồng (overloading).
public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach() {
    }

    // Overloading constructor (rút gọn)
    public Sach(String maSach, String tenSach, double donGia, int soLuong) {
        this(maSach, tenSach, "Chua ro", "Chua ro", 2024, donGia, soLuong);
    }

    // Overloading constructor (đầy đủ)
    public Sach(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                int namXuatBan, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.nhaXuatBan = nhaXuatBan;
        this.namXuatBan = namXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    // Getter và Setter
    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    // Phương thức trừu tượng bắt buộc lớp con cài đặt
    public abstract String getLoaiSach();

    @Override
    public abstract double tinhThanhTien();

    // Minh họa Overloading: tính tiền có áp dụng giảm giá theo %
    public double tinhThanhTien(double phanTramGiamGia) {
        double goc = tinhThanhTien();
        return goc * (1.0 - phanTramGiamGia / 100.0);
    }

    @Override
    public String toString() {
        return String.format("[%s] Ma=%s | Ten=%s | TacGia=%s | NXB=%s | NamXB=%d | DonGia=%.0f | SL=%d",
                getLoaiSach(), maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
    }
}
