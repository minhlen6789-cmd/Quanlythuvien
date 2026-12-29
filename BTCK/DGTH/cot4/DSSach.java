package cot4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// CỘT 4: Lớp DSSach quản lý danh sách sách, thống kê và đọc/ghi file SACH.TXT
// bằng FileWriter/BufferedWriter và FileReader/BufferedReader kèm kiểm tra dữ liệu.
public class DSSach {
    private final ArrayList<Sach> danhSach;

    public DSSach() {
        this.danhSach = new ArrayList<>();
    }

    public ArrayList<Sach> getDanhSach() {
        return danhSach;
    }

    public void themSach(Sach sach) throws DuLieuKhongHopLeException, TrungMaSachException {
        if (sach == null) {
            throw new DuLieuKhongHopLeException("Doi tuong sach khong duoc null!");
        }
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                throw new TrungMaSachException("Ma sach '" + sach.getMaSach() + "' da ton tai!");
            }
        }
        danhSach.add(sach);
    }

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

    public void suaSach(String maSach, String tenMoi, String tacGiaMoi, String nxbMoi,
                        int namXBMoi, double donGiaMoi, int soLuongMoi, String thuocTinhRieng)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        Sach sach = timKiemTheoMa(maSach);
        sach.setTenSach(tenMoi);
        sach.setTacGia(tacGiaMoi);
        sach.setNhaXuatBan(nxbMoi);
        sach.setNamXuatBan(namXBMoi);
        sach.setDonGia(donGiaMoi);
        sach.setSoLuong(soLuongMoi);

        if (sach instanceof SachGiaoKhoa) {
            ((SachGiaoKhoa) sach).setTinhTrang(thuocTinhRieng);
        } else if (sach instanceof SachThamKhao) {
            try {
                double thueMoi = Double.parseDouble(thuocTinhRieng.trim());
                ((SachThamKhao) sach).setThue(thueMoi);
            } catch (NumberFormatException e) {
                throw new DuLieuKhongHopLeException("Thue phai la so hop le!");
            }
        }
    }

    public void xoaSach(String maSach) throws KhongTimThaySachException {
        Sach sach = timKiemTheoMa(maSach);
        danhSach.remove(sach);
    }

    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach hien dang trong.");
            return;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.printf("%2d. %s%n", i + 1, danhSach.get(i));
        }
    }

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

    public void thongKe() {
        int demSGK = 0;
        int demSTK = 0;
        int tongSL = 0;
        for (Sach s : danhSach) {
            tongSL += s.getSoLuong();
            if (s instanceof SachGiaoKhoa) demSGK++;
            else if (s instanceof SachThamKhao) demSTK++;
        }
        System.out.println("THONG KE THU VIEN");
        System.out.printf("So dau Sach Giao Khoa   : %d%n", demSGK);
        System.out.printf("So dau Sach Tham Khao   : %d%n", demSTK);
        System.out.printf("Tong so cuon sach       : %d%n", tongSL);
        System.out.printf("Tong tien Sach Giao Khoa: %,.0f VND%n", tinhTongTienSGK());
        System.out.printf("Tong tien Sach Tham Khao: %,.0f VND%n", tinhTongTienSTK());
        System.out.printf("Tong tien tat ca sach   : %,.0f VND%n", tinhTongTienTatCa());
        try {
            System.out.printf("TB don gia Sach Tham Khao: %,.0f VND%n", tinhTrungBinhDonGiaSTK());
        } catch (KhongTimThaySachException e) {
            System.out.println("TB don gia Sach Tham Khao: Chua co du lieu");
        }
    }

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
            throw new KhongTimThaySachException("Khong co sach tham khao trong danh sach!");
        }
        return tongDonGia / dem;
    }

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
            throw new KhongTimThaySachException("Khong tim thay sach giao khoa cua NXB: " + nhaXuatBan);
        }
        return ketQua;
    }

    public void sapXepTheoDonGiaTangDan() {
        danhSach.sort(Comparator.comparingDouble(Sach::getDonGia));
    }

    // 3. Ghi dữ liệu sách vào file SACH.TXT bằng FileWriter và BufferedWriter
    public void ghiFile(String tenFile) throws IOException {
        try (FileWriter fw = new FileWriter(tenFile);
             BufferedWriter bw = new BufferedWriter(fw)) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    // 4 & 5. Đọc dữ liệu từ file SACH.TXT bằng FileReader, BufferedReader và kiểm tra dữ liệu sau khi đọc
    public void docFile(String tenFile) throws IOException {
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new IOException("Khong tim thay file: " + file.getAbsolutePath());
        }

        ArrayList<Sach> dsTam = new ArrayList<>();
        int soDong = 0;
        int soHopLe = 0;
        int soLoi = 0;

        try (FileReader fr = new FileReader(file);
             BufferedReader br = new BufferedReader(fr)) {
            String line;
            while ((line = br.readLine()) != null) {
                soDong++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split("\\|");
                if (parts.length != 9) {
                    System.out.println("  [Loi dong " + soDong + "] Sai so cot (can 9 cot, nhan " + parts.length + "): " + line);
                    soLoi++;
                    continue;
                }

                try {
                    String loai = parts[0].trim().toUpperCase();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    String tacGia = parts[3].trim();
                    String nxb = parts[4].trim();
                    int namXB = Integer.parseInt(parts[5].trim());
                    double donGia = Double.parseDouble(parts[6].trim());
                    int soLuong = Integer.parseInt(parts[7].trim());
                    String rieng = parts[8].trim();

                    // Kiểm tra trùng mã ngay trong quá trình đọc file
                    boolean trungMa = false;
                    for (Sach s : dsTam) {
                        if (s.getMaSach().equalsIgnoreCase(ma)) {
                            trungMa = true;
                            break;
                        }
                    }
                    if (trungMa) {
                        throw new TrungMaSachException("Trung ma sach '" + ma + "' trong file!");
                    }

                    Sach sach;
                    if ("SGK".equals(loai)) {
                        sach = new SachGiaoKhoa(ma, ten, tacGia, nxb, namXB, donGia, soLuong, rieng);
                    } else if ("STK".equals(loai)) {
                        double thue = Double.parseDouble(rieng);
                        sach = new SachThamKhao(ma, ten, tacGia, nxb, namXB, donGia, soLuong, thue);
                    } else {
                        throw new DuLieuKhongHopLeException("Loai sach khong hop le (chi nhan SGK hoac STK): " + loai);
                    }

                    dsTam.add(sach);
                    soHopLe++;
                } catch (NumberFormatException e) {
                    System.out.println("  [Loi dong " + soDong + "] Sai dinh dang so: " + e.getMessage());
                    soLoi++;
                } catch (DuLieuKhongHopLeException | TrungMaSachException e) {
                    System.out.println("  [Loi dong " + soDong + "] " + e.getMessage());
                    soLoi++;
                }
            }
        }

        // Cập nhật danh sách chính sau khi kiểm tra xong
        danhSach.clear();
        danhSach.addAll(dsTam);
        System.out.printf("Doc file '%s' hoan tat: %d dong hop le, %d dong loi bi bo qua.%n",
                tenFile, soHopLe, soLoi);
    }
}
