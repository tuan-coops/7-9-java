package model;

public class LopHoc implements Displayable {
    private static final long serialVersionUID = 1L;
    private static int nextId = 100; // 3 chữ số

    private int maLop;
    private String tenLop;
    private int soSinhVien;

    public LopHoc() {
        this.maLop = nextId++;
    }

    public LopHoc(String tenLop, int soSinhVien) {
        this.maLop = nextId++;
        this.tenLop = tenLop;
        this.soSinhVien = soSinhVien;
    }

    public static void setNextId(int maxId) {
        if (maxId >= nextId) nextId = maxId + 1;
    }

    public int getMaLop() {
        return maLop;
    }

    public String getTenLop() {
        return tenLop;
    }

    public void setTenLop(String tenLop) {
        this.tenLop = tenLop;
    }

    public int getSoSinhVien() {
        return soSinhVien;
    }

    public void setSoSinhVien(int soSinhVien) {
        this.soSinhVien = soSinhVien;
    }

    @Override
    public Object[] toObject() {
        return new Object[]{maLop, tenLop, soSinhVien};
    }

    @Override
    public String toString() {
        return maLop + " - " + tenLop;
    }
}
