package cot3;

import java.time.Year;

//CỘT 3: Lớp trừu tượng Sach tích hợp kiểm tra dữ liệu và phát sinh ngoại lệ (throw / throws).

public abstract class Sach implements ITinhTien {
    public static final int NAM_XUAT_BAN_TOI_THIEU = 1900;

    private String maSach;
    private String tenSach;
    private String tacGia;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach(String maSach, String tenSach, String tacGia, String nhaXuatBan,
            int namXuatBan, double donGia, int soLuong) throws DuLieuKhongHopLeException {
        setMaSach(maSach);
        setTenSach(tenSach);
        setTacGia(tacGia);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) throws DuLieuKhongHopLeException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Ma sach khong duoc de trong!");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) throws DuLieuKhongHopLeException {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Ten sach khong duoc de trong!");
        }
        this.tenSach = tenSach.trim();
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) throws DuLieuKhongHopLeException {
        if (tacGia == null || tacGia.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Tac gia khong duoc de trong!");
        }
        this.tacGia = tacGia.trim();
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLeException {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Nha xuat ban khong duoc de trong!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    // 6 & 7. Kiểm tra dữ liệu năm xuất bản và phát sinh ngoại lệ
    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < NAM_XUAT_BAN_TOI_THIEU || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLeException(
                    "Nam xuat ban khong hop le (" + namXuatBan + "). Phai tu "
                            + NAM_XUAT_BAN_TOI_THIEU + " den " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) throws DuLieuKhongHopLeException {
        if (donGia <= 0) {
            throw new DuLieuKhongHopLeException("Don gia phai lon hon 0 (gia tri: " + donGia + ")!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    // 6 & 7. Kiểm tra dữ liệu số lượng và phát sinh ngoại lệ
    public void setSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        if (soLuong <= 0) {
            throw new DuLieuKhongHopLeException("So luong phai lon hon 0 (gia tri: " + soLuong + ")!");
        }
        this.soLuong = soLuong;
    }

    public abstract String getLoaiSach();

    @Override
    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return String.format("[%s] Ma=%-6s | Ten=%-25s | TacGia=%-15s | NXB=%-16s | Nam=%d | DonGia=%9.0f | SL=%3d",
                getLoaiSach(), maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
    }
}
