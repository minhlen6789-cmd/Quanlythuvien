package cot3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// CỘT 3: Lớp DSSach quản lý danh sách sách bằng ArrayList<Sach>
// kèm đầy đủ thao tác CRUD, thống kê và xử lý ngoại lệ.
public class DSSach {
    private final ArrayList<Sach> danhSach;

    public DSSach() {
        this.danhSach = new ArrayList<>();
    }

    public ArrayList<Sach> getDanhSach() {
        return danhSach;
    }

    // 2. Thêm sách (kiểm tra null & trùng mã sách)
    public void themSach(Sach sach) throws DuLieuKhongHopLeException, TrungMaSachException {
        if (sach == null) {
            throw new DuLieuKhongHopLeException("Doi tuong sach khong duoc null!");
        }
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                throw new TrungMaSachException("Ma sach '" + sach.getMaSach() + "' da ton tai trong danh sach!");
            }
        }
        danhSach.add(sach);
    }

    // 2. Tìm kiếm sách theo mã (phát sinh ngoại lệ nếu không tìm thấy)
    public Sach timKiemTheoMa(String maSach) throws KhongTimThaySachException {
        if (maSach != null) {
            for (Sach s : danhSach) {
                if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                    return s;
                }
            }
        }
        throw new KhongTimThaySachException("Khong tim thay sach co ma: " + maSach);
    }

    // Tìm kiếm sách theo tên (gần đúng)
    public List<Sach> timKiemTheoTen(String tuKhoa) throws KhongTimThaySachException {
        List<Sach> ketQua = new ArrayList<>();
        if (tuKhoa != null && !tuKhoa.trim().isEmpty()) {
            String key = tuKhoa.trim().toLowerCase();
            for (Sach s : danhSach) {
                if (s.getTenSach().toLowerCase().contains(key)) {
                    ketQua.add(s);
                }
            }
        }
        if (ketQua.isEmpty()) {
            throw new KhongTimThaySachException("Khong tim thay sach nao chua tu khoa: " + tuKhoa);
        }
        return ketQua;
    }

    // 2. Sửa thông tin chung của sách theo mã
    public void suaSach(String maSach, String tenMoi, String tacGiaMoi, String nxbMoi,
                        int namXBMoi, double donGiaMoi, int soLuongMoi)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        Sach sach = timKiemTheoMa(maSach);
        sach.setTenSach(tenMoi);
        sach.setTacGia(tacGiaMoi);
        sach.setNhaXuatBan(nxbMoi);
        sach.setNamXuatBan(namXBMoi);
        sach.setDonGia(donGiaMoi);
        sach.setSoLuong(soLuongMoi);
    }

    // 2. Xóa sách theo mã
    public void xoaSach(String maSach) throws KhongTimThaySachException {
        Sach sach = timKiemTheoMa(maSach);
        danhSach.remove(sach);
    }

    // 2. Hiển thị danh sách sách
    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach hien dang trong.");
            return;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.printf("%2d. %s%n", i + 1, danhSach.get(i));
        }
    }

    // 3. Thống kê tổng tiền từng loại sách và tổng tiền tất cả sách
    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public void thongKeTongTien() {
        int demSGK = 0;
        int demSTK = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) demSGK++;
            else if (s instanceof SachThamKhao) demSTK++;
        }
        System.out.println("THONG KE TONG TIEN");
        System.out.printf("Sach Giao Khoa (%d dau sach) : %,.0f VND%n", demSGK, tinhTongTienSGK());
        System.out.printf("Sach Tham Khao (%d dau sach) : %,.0f VND%n", demSTK, tinhTongTienSTK());
        System.out.printf("Tong cong (%d dau sach)      : %,.0f VND%n", danhSach.size(), tinhTongTienTatCa());
    }

    // 4. Tính trung bình đơn giá sách tham khảo
    public double tinhTrungBinhDonGiaSTK() throws KhongTimThaySachException {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new KhongTimThaySachException("Khong co sach tham khao nao de tinh trung binh don gia!");
        }
        return tongDonGia / dem;
    }

    // 5. Xuất sách giáo khoa theo nhà xuất bản
    public List<SachGiaoKhoa> xuatSGKTheoNXB(String nhaXuatBan) throws KhongTimThaySachException {
        List<SachGiaoKhoa> ketQua = new ArrayList<>();
        if (nhaXuatBan != null && !nhaXuatBan.trim().isEmpty()) {
            String key = nhaXuatBan.trim();
            for (Sach s : danhSach) {
                if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(key)) {
                    ketQua.add((SachGiaoKhoa) s);
                }
            }
        }
        if (ketQua.isEmpty()) {
            throw new KhongTimThaySachException("Khong tim thay sach giao khoa nao cua NXB: " + nhaXuatBan);
        }
        return ketQua;
    }

    // 8. Bổ sung: Sắp xếp danh sách theo đơn giá tăng dần
    public void sapXepTheoDonGiaTangDan() {
        danhSach.sort(Comparator.comparingDouble(Sach::getDonGia));
    }
}
