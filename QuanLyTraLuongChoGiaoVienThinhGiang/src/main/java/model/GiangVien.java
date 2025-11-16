package model;

import java.io.Serializable;

public class GiangVien implements Serializable {
    private static int sma = 100;

    private int maGV;
    private String hoTen;
    private String diaChi;
    private String trinhDo;   // GS-TS, PGS-TS, Giảng viên chính, Th.S

    public GiangVien() {}

    public GiangVien(String hoTen, String diaChi, String trinhDo) {
        setHoTen(hoTen);
        setDiaChi(diaChi);
        setTrinhDo(trinhDo);
        this.maGV = sma++;
    }

    public GiangVien(int maGV, String hoTen, String diaChi, String trinhDo) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.trinhDo = trinhDo;
    }

    public static void capNhatSma(int max) {
        if (max >= sma) sma = max + 1;
    }

    public int getMaGV() {
        return maGV;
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

    public String getTrinhDo() {
        return trinhDo;
    }

    public void setTrinhDo(String trinhDo) {
        if (trinhDo == null || trinhDo.trim().isEmpty())
            throw new IllegalArgumentException("Trình độ không được trống");
        this.trinhDo = trinhDo.trim();
    }

    @Override
    public String toString() {
        return maGV + " - " + hoTen;
    }
}
