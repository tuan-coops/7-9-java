package model;

public class PhongHoc implements Displayable {
    private static final long serialVersionUID = 1L;
    private static int nextId = 10000;   // 5 chữ số

    private int maPhong;
    private String tenPhong;
    private int soGhe;
    private String kieuPhong; // hội thảo, thực hành, lý thuyết

    public PhongHoc() {
        this.maPhong = nextId++;
    }

    public PhongHoc(String tenPhong, int soGhe, String kieuPhong) {
        this.maPhong = nextId++;
        this.tenPhong = tenPhong;
        this.soGhe = soGhe;
        this.kieuPhong = kieuPhong;
    }

    public static void setNextId(int maxId) {
        if (maxId >= nextId) nextId = maxId + 1;
    }

    public int getMaPhong() {
        return maPhong;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }

    public int getSoGhe() {
        return soGhe;
    }

    public void setSoGhe(int soGhe) {
        this.soGhe = soGhe;
    }

    public String getKieuPhong() {
        return kieuPhong;
    }

    public void setKieuPhong(String kieuPhong) {
        this.kieuPhong = kieuPhong;
    }

    @Override
    public Object[] toObject() {
        return new Object[]{maPhong, tenPhong, soGhe, kieuPhong};
    }

    @Override
    public String toString() {
        return maPhong + " - " + tenPhong;
    }
}
