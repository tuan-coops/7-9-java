package model;

import java.io.Serializable;

public class DuAn implements Serializable {
    private static int sma = 10000;   // 5 chữ số

    private int maDA;
    private String tenDA;
    private String kieu;          // nhỏ / trung bình / lớn
    private double tongKinhPhi;

    public DuAn(String tenDA, String kieu, double tongKinhPhi) {
        setTenDA(tenDA);
        setKieu(kieu);
        setTongKinhPhi(tongKinhPhi);
        this.maDA = sma++;
    }

    public DuAn(int maDA, String tenDA, String kieu, double tongKinhPhi) {
        this.maDA = maDA;
        this.tenDA = tenDA;
        this.kieu = kieu;
        this.tongKinhPhi = tongKinhPhi;
    }

    public static void capNhatSma(int max) {
        if (max >= sma) sma = max + 1;
    }

    public int getMaDA() {
        return maDA;
    }

    public String getTenDA() {
        return tenDA;
    }

    public void setTenDA(String tenDA) {
        if (tenDA == null || tenDA.trim().isEmpty())
            throw new IllegalArgumentException("Tên dự án không được trống");
        this.tenDA = tenDA.trim();
    }

    public String getKieu() {
        return kieu;
    }

    public void setKieu(String kieu) {
        if (kieu == null || kieu.trim().isEmpty())
            throw new IllegalArgumentException("Kiểu dự án không được trống");
        this.kieu = kieu.trim();
    }

    public double getTongKinhPhi() {
        return tongKinhPhi;
    }

    public void setTongKinhPhi(double tongKinhPhi) {
        if (tongKinhPhi <= 0)
            throw new IllegalArgumentException("Tổng kinh phí phải > 0");
        this.tongKinhPhi = tongKinhPhi;
    }

    @Override
    public String toString() {
        return maDA + " - " + tenDA;
    }
}
