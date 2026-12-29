package cot1;

import java.time.Year;

// CỘT 1: XÂY DỰNG LỚP VÀ ĐỐI TƯỢNG
// Lớp Sach minh họa tính đóng gói (private), constructor, getter/setter và các phương thức cơ bản.
public class Sach {
    // 1 & 2. Thuộc tính private (tính đóng gói)
    private String maSach;
    private String tenSach;
    private String tacGia;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    // 3. Constructor mặc định (không tham số)
    public Sach() {
        this.maSach = "CHUA_CO";
        this.tenSach = "Chua dat ten";
        this.tacGia = "Chua ro";
        this.nhaXuatBan = "Chua ro";
        this.namXuatBan = Year.now().getValue();
        this.donGia = 0;
        this.soLuong = 0;
    }

    // 3. Constructor đầy đủ tham số
    public Sach(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                int namXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setTacGia(tacGia);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    // 4. Đầy đủ getter và setter (có kiểm tra hợp lệ cơ bản)
    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach != null && !maSach.trim().isEmpty()) {
            this.maSach = maSach.trim();
        } else {
            this.maSach = "CHUA_CO";
        }
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        if (tenSach != null && !tenSach.trim().isEmpty()) {
            this.tenSach = tenSach.trim();
        } else {
            this.tenSach = "Chua dat ten";
        }
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        if (tacGia != null && !tacGia.trim().isEmpty()) {
            this.tacGia = tacGia.trim();
        } else {
            this.tacGia = "Chua ro";
        }
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan != null && !nhaXuatBan.trim().isEmpty()) {
            this.nhaXuatBan = nhaXuatBan.trim();
        } else {
            this.nhaXuatBan = "Chua ro";
        }
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan >= 1900 && namXuatBan <= namHienTai) {
            this.namXuatBan = namXuatBan;
        } else {
            System.out.println("Canh bao: Nam xuat ban khong hop le (" + namXuatBan + "), gan mac dinh " + namHienTai);
            this.namXuatBan = namHienTai;
        }
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Canh bao: Don gia khong duoc am, gan mac dinh 0.");
            this.donGia = 0;
        }
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            System.out.println("Canh bao: So luong khong duoc am, gan mac dinh 0.");
            this.soLuong = 0;
        }
    }

    // 6. Bổ sung các phương thức hợp lý: tính thành tiền, cập nhật số lượng, hiển thị
    public double tinhThanhTien() {
        return this.donGia * this.soLuong;
    }

    public boolean laSachMoi() {
        return (Year.now().getValue() - this.namXuatBan) <= 3;
    }

    public void hienThiThongTin() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return String.format(
                "Sach[Ma=%s | Ten=%s | TacGia=%s | NXB=%s | NamXB=%d | DonGia=%.0f | SL=%d | ThanhTien=%.0f | %s]",
                maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong,
                tinhThanhTien(), laSachMoi() ? "Sach moi" : "Sach cu"
        );
    }
}
