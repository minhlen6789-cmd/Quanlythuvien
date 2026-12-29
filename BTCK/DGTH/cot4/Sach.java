package cot4;

import java.time.Year;

// CỘT 4: Lớp trừu tượng Sach hoàn chỉnh dùng cho chương trình quản lý thư viện.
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
        if (maSach.contains("|")) {
            throw new DuLieuKhongHopLeException("Ma sach khong duoc chua ky tu '|'!");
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
        if (tenSach.contains("|")) {
            throw new DuLieuKhongHopLeException("Ten sach khong duoc chua ky tu '|'!");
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
        if (tacGia.contains("|")) {
            throw new DuLieuKhongHopLeException("Tac gia khong duoc chua ky tu '|'!");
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
        if (nhaXuatBan.contains("|")) {
            throw new DuLieuKhongHopLeException("Nha xuat ban khong duoc chua ky tu '|'!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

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
            throw new DuLieuKhongHopLeException("Don gia phai lon hon 0!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        if (soLuong <= 0) {
            throw new DuLieuKhongHopLeException("So luong phai lon hon 0!");
        }
        this.soLuong = soLuong;
    }

    public abstract String getLoaiSach();

    @Override
    public abstract double tinhThanhTien();

    // Chuyển thông tin sách thành chuỗi 1 dòng để ghi vào file SACH.TXT
    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format("[%s] Ma=%-6s | Ten=%-25s | TacGia=%-15s | NXB=%-16s | Nam=%d | DonGia=%9.0f | SL=%3d",
                getLoaiSach(), maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
    }
}
