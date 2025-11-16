package model;

public class PhanCong implements Displayable {
    private static final long serialVersionUID = 1L;

    private int maNV;
    private String tenNV;
    private int maDA;
    private String tenDA;
    private int soNgay;
    private String viTri;

    public PhanCong(int maNV, String tenNV,
                    int maDA, String tenDA,
                    int soNgay, String viTri) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.maDA = maDA;
        this.tenDA = tenDA;
        this.soNgay = soNgay;
        this.viTri = viTri;
    }

    public int getMaNV() {
        return maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public int getMaDA() {
        return maDA;
    }

    public String getTenDA() {
        return tenDA;
    }

    public int getSoNgay() {
        return soNgay;
    }

    public String getViTri() {
        return viTri;
    }

    public void setSoNgay(int soNgay) {
        this.soNgay = soNgay;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

    @Override
    public Object[] toObject() {
        return new Object[]{ maNV, tenNV, maDA, tenDA, soNgay, viTri };
    }
}
