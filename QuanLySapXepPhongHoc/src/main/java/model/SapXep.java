package model;

public class SapXep implements Displayable {
    private static final long serialVersionUID = 1L;

    private int maPhong;
    private String tenPhong;
    private int maLop;
    private String tenLop;
    private String kipHoc; // Ví dụ: "Kíp 1", "Kíp 2", hoặc "Sáng 2",...

    public SapXep(int maPhong, String tenPhong,
                  int maLop, String tenLop,
                  String kipHoc) {
        this.maPhong = maPhong;
        this.tenPhong = tenPhong;
        this.maLop = maLop;
        this.tenLop = tenLop;
        this.kipHoc = kipHoc;
    }

    public int getMaPhong() {
        return maPhong;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public int getMaLop() {
        return maLop;
    }

    public String getTenLop() {
        return tenLop;
    }

    public String getKipHoc() {
        return kipHoc;
    }

    public void setKipHoc(String kipHoc) {
        this.kipHoc = kipHoc;
    }

    @Override
    public Object[] toObject() {
        return new Object[]{maPhong, tenPhong, maLop, tenLop, kipHoc};
    }
}
