package model;

import java.io.Serializable;

public class KeKhaiGiangDay implements Serializable, TinhTienCong {
    private GiangVien giangVien;
    private MonHoc monHoc;
    private int soLop;    // 1..3

    public KeKhaiGiangDay(GiangVien gv, MonHoc mh, int soLop) {
        this.giangVien = gv;
        this.monHoc = mh;
        setSoLop(soLop);
    }

    public GiangVien getGiangVien() {
        return giangVien;
    }

    public MonHoc getMonHoc() {
        return monHoc;
    }

    public int getSoLop() {
        return soLop;
    }

    public void setSoLop(int soLop) {
        if (soLop <= 0 || soLop > 3)
            throw new IllegalArgumentException("Số lớp phải từ 1 đến 3");
        this.soLop = soLop;
    }

    public int getTongTiet() {
        return soLop * monHoc.getTongSoTiet();
    }

    public int getTongTietLyThuyet() {
        return soLop * monHoc.getSoTietLyThuyet();
    }

    public int getTongTietThucHanh() {
        return soLop * monHoc.getSoTietThucHanh();
    }

    @Override
    public double tinhTienCong() {
        double lt = getTongTietLyThuyet() * monHoc.getMucKinhPhi();
        double th = getTongTietThucHanh() * monHoc.getMucKinhPhi() * 0.7;
        return lt + th;
    }
}
