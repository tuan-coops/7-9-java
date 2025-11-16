package controller;

import io.IOFile;
import java.util.ArrayList;
import java.util.List;
import model.NhanVien;

public class QlyNhanVien {

    private final String FILE_NV = "NV.DAT";
    private List<NhanVien> listNV;

    public QlyNhanVien() {
        listNV = new ArrayList<>();
        loadFromFile();
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        listNV = IOFile.read(FILE_NV);
        if (listNV == null) listNV = new ArrayList<>();

        int maxId = 0;
        for (NhanVien n : listNV) {
            if (n.getMaNV() > maxId) maxId = n.getMaNV();
        }
        NhanVien.setNextId(maxId);
    }

    public void saveToFile() {
        IOFile.write(FILE_NV, listNV);
    }

    public List<NhanVien> getAll() {
        return listNV;
    }

    public NhanVien add(String ten, String diaChi, String chuyenMon) throws Exception {
        if (ten == null || ten.trim().isEmpty())
            throw new Exception("Họ tên không được để trống");
        if (diaChi == null || diaChi.trim().isEmpty())
            throw new Exception("Địa chỉ không được để trống");
        if (chuyenMon == null || chuyenMon.trim().isEmpty())
            throw new Exception("Chuyên môn không được để trống");

        NhanVien nv = new NhanVien(ten.trim(), diaChi.trim(), chuyenMon.trim());
        listNV.add(nv);
        return nv;
    }

    public void update(int index, String ten, String diaChi, String chuyenMon) throws Exception {
        if (index < 0 || index >= listNV.size())
            throw new Exception("Chưa chọn nhân viên để sửa");

        add(ten, diaChi, chuyenMon);
        listNV.remove(listNV.size() - 1);

        NhanVien n = listNV.get(index);
        n.setHoTen(ten.trim());
        n.setDiaChi(diaChi.trim());
        n.setChuyenMon(chuyenMon.trim());
    }
}
