package model;

public class DuAn implements Displayable {
    private static final long serialVersionUID = 1L;

    // sinh mã tự động 5 chữ số
    private static int nextId = 10000;

    private int maDA;
    private String tenDA;
    private String kieuDA;       // "Nhỏ", "Trung bình", "Lớn"
    private double tongKinhPhi;

    public DuAn() {
        this.maDA = nextId++;
    }

    public DuAn(String tenDA, String kieuDA, double tongKinhPhi) {
        this.maDA = nextId++;
        this.tenDA = tenDA;
        this.kieuDA = kieuDA;
        this.tongKinhPhi = tongKinhPhi;
    }

    // dùng khi load từ file để đồng bộ mã tự tăng
    public static void setNextId(int maxIdInFile) {
        if (maxIdInFile >= nextId) {
            nextId = maxIdInFile + 1;
        }
    }

    public int getMaDA() {
        return maDA;
    }

    public String getTenDA() {
        return tenDA;
    }

    public void setTenDA(String tenDA) {
        this.tenDA = tenDA;
    }

    public String getKieuDA() {
        return kieuDA;
    }

    public void setKieuDA(String kieuDA) {
        this.kieuDA = kieuDA;
    }

    public double getTongKinhPhi() {
        return tongKinhPhi;
    }

    public void setTongKinhPhi(double tongKinhPhi) {
        this.tongKinhPhi = tongKinhPhi;
    }

    @Override
    public Object[] toObject() {
        return new Object[]{ maDA, tenDA, kieuDA, tongKinhPhi };
    }

    @Override
    public String toString() {
        return maDA + " - " + tenDA;
    }
}
