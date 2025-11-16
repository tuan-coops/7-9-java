package model;

import java.io.Serializable;

public class MonHoc implements Serializable {
    private static int sma = 100;   // sẽ cập nhật lại khi đọc file

    private int maMon;
    private String tenMon;
    private int tongSoTiet;
    private int soTietLyThuyet;
    private double mucKinhPhi; // tiền 1 tiết lý thuyết

    public MonHoc() {
    }

    public MonHoc(String tenMon, int tongSoTiet,
                  int soTietLyThuyet, double mucKinhPhi) {

        setTenMon(tenMon);
        setTongSoTiet(tongSoTiet);
        setSoTietLyThuyet(soTietLyThuyet);
        setMucKinhPhi(mucKinhPhi);

        this.maMon = sma++;
    }

    // dùng khi load từ file
    public MonHoc(int maMon, String tenMon, int tongSoTiet,
                  int soTietLyThuyet, double mucKinhPhi) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.tongSoTiet = tongSoTiet;
        this.soTietLyThuyet = soTietLyThuyet;
        this.mucKinhPhi = mucKinhPhi;
    }

    public static void capNhatSma(int max) {
        if (max >= sma) sma = max + 1;
    }

    public int getMaMon() {
        return maMon;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        if (tenMon == null || tenMon.trim().isEmpty())
            throw new IllegalArgumentException("Tên môn không được để trống");
        this.tenMon = tenMon.trim();
    }

    public int getTongSoTiet() {
        return tongSoTiet;
    }

    public void setTongSoTiet(int tongSoTiet) {
        if (tongSoTiet <= 0)
            throw new IllegalArgumentException("Tổng số tiết > 0");
        this.tongSoTiet = tongSoTiet;
    }

    public int getSoTietLyThuyet() {
        return soTietLyThuyet;
    }

    public void setSoTietLyThuyet(int soTietLyThuyet) {
        if (soTietLyThuyet < 0 || soTietLyThuyet > tongSoTiet)
            throw new IllegalArgumentException("Số tiết LT không hợp lệ");
        this.soTietLyThuyet = soTietLyThuyet;
    }

    public double getMucKinhPhi() {
        return mucKinhPhi;
    }

    public void setMucKinhPhi(double mucKinhPhi) {
        if (mucKinhPhi <= 0)
            throw new IllegalArgumentException("Mức kinh phí > 0");
        this.mucKinhPhi = mucKinhPhi;
    }

    public int getSoTietThucHanh() {
        return tongSoTiet - soTietLyThuyet;
    }

    @Override
    public String toString() {
        return maMon + " - " + tenMon;
    }
}
