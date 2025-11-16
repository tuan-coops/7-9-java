package model;

import java.io.Serializable;

public class NhanVien implements Serializable {
    private static int sma = 10000;

    private int maNV;
    private String hoTen;
    private String diaChi;
    private String chuyenMon;

    public NhanVien(String hoTen, String diaChi, String chuyenMon) {
        setHoTen(hoTen);
        setDiaChi(diaChi);
        setChuyenMon(chuyenMon);
        this.maNV = sma++;
    }

    public NhanVien(int maNV, String hoTen, String diaChi, String chuyenMon) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.chuyenMon = chuyenMon;
    }

    public static void capNhatSma(int max) {
        if (max >= sma) sma = max + 1;
    }

    public int getMaNV() {
        return maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        if (hoTen == null || hoTen.trim().isEmpty())
            throw new IllegalArgumentException("Họ tên không được trống");
        this.hoTen = hoTen.trim();
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        if (diaChi == null || diaChi.trim().isEmpty())
            throw new IllegalArgumentException("Địa chỉ không được trống");
        this.diaChi = diaChi.trim();
    }

    public String getChuyenMon() {
        return chuyenMon;
    }

    public void setChuyenMon(String chuyenMon) {
        if (chuyenMon == null || chuyenMon.trim().isEmpty())
            throw new IllegalArgumentException("Chuyên môn không được trống");
        this.chuyenMon = chuyenMon.trim();
    }

    @Override
    public String toString() {
        return maNV + " - " + hoTen;
    }
}
