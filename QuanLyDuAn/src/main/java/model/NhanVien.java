package model;

public class NhanVien implements Displayable {
    private static final long serialVersionUID = 1L;

    private static int nextId = 10000;

    private int maNV;
    private String hoTen;
    private String diaChi;
    private String chuyenMon;

    public NhanVien() {
        this.maNV = nextId++;
    }

    public NhanVien(String hoTen, String diaChi, String chuyenMon) {
        this.maNV = nextId++;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.chuyenMon = chuyenMon;
    }

    public static void setNextId(int maxIdInFile) {
        if (maxIdInFile >= nextId) {
            nextId = maxIdInFile + 1;
        }
    }

    public int getMaNV() {
        return maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getChuyenMon() {
        return chuyenMon;
    }

    public void setChuyenMon(String chuyenMon) {
        this.chuyenMon = chuyenMon;
    }

    @Override
    public Object[] toObject() {
        return new Object[]{ maNV, hoTen, diaChi, chuyenMon };
    }

    @Override
    public String toString() {
        return maNV + " - " + hoTen;
    }
}
