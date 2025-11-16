package model;

import java.io.Serializable;

public class PhanCong implements Serializable, TinhSoNgay {
    private NhanVien nhanVien;
    private DuAn duAn;
    private int soNgay;
    private String viTri;

    public PhanCong(NhanVien nv, DuAn da, int soNgay, String viTri) {
        this.nhanVien = nv;
        this.duAn = da;
        setSoNgay(soNgay);
        setViTri(viTri);
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public DuAn getDuAn() {
        return duAn;
    }

    public int getSoNgay() {
        return soNgay;
    }

    public void setSoNgay(int soNgay) {
        if (soNgay <= 0)
            throw new IllegalArgumentException("Số ngày phải > 0");
        this.soNgay = soNgay;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        if (viTri == null || viTri.trim().isEmpty())
            throw new IllegalArgumentException("Vị trí không được trống");
        this.viTri = viTri.trim();
    }

    @Override
    public int getSoNgayThamGia() {
        return soNgay;
    }
}
