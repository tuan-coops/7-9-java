package controller;

import io.IOFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import model.DuAn;
import model.NhanVien;
import model.PhanCong;

public class QlyPhanCong {

    private final String FILE_PC = "PHANCONG.DAT";

    private List<PhanCong> listPC;
    private List<NhanVien> listNV;
    private List<DuAn> listDA;

    public QlyPhanCong(List<NhanVien> nvList, List<DuAn> daList) {
        this.listNV = nvList;
        this.listDA = daList;
        listPC = new ArrayList<>();
        loadFromFile();
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        listPC = IOFile.read(FILE_PC);
        if (listPC == null) listPC = new ArrayList<>();
    }

    public void saveToFile() {
        IOFile.write(FILE_PC, listPC);
    }

    public List<PhanCong> getAll() {
        return listPC;
    }

    public PhanCong add(NhanVien nv, DuAn da, String soNgay, String viTri) throws Exception {
        if (nv == null) throw new Exception("Chưa chọn nhân viên");
        if (da == null) throw new Exception("Chưa chọn dự án");
        if (viTri == null || viTri.trim().isEmpty())
            throw new Exception("Vị trí không được để trống");
        if (soNgay == null || soNgay.trim().isEmpty())
            throw new Exception("Số ngày không được để trống");

        int sn;
        try {
            sn = Integer.parseInt(soNgay.trim());
        } catch (Exception e) {
            throw new Exception("Số ngày phải là số nguyên");
        }
        if (sn <= 0) throw new Exception("Số ngày phải > 0");

        PhanCong pcMoi = new PhanCong(
                nv.getMaNV(), nv.getHoTen(),
                da.getMaDA(), da.getTenDA(),
                sn, viTri.trim()
        );

        if (!isValid(pcMoi))
            throw new Exception("Một nhân viên không thể tham gia cùng một dự án với hai vị trí khác nhau!");

        listPC.add(pcMoi);
        return pcMoi;
    }

    private boolean isValid(PhanCong pcMoi) {
        for (PhanCong pc : listPC) {
            if (pc.getMaNV() == pcMoi.getMaNV()
                && pc.getMaDA() == pcMoi.getMaDA()
                && !pc.getViTri().equalsIgnoreCase(pcMoi.getViTri())) {
                return false;
            }
        }
        return true;
    }

    public void sortByTenNV() {
        Collections.sort(listPC, Comparator.comparing(PhanCong::getTenNV));
    }

    public void sortBySoNgayDesc() {
        Collections.sort(listPC, (a, b) -> Integer.compare(b.getSoNgay(), a.getSoNgay()));
    }

    public List<PhanCong> search(String keyword) {
        List<PhanCong> result = new ArrayList<>();
        if (keyword == null) return result;

        String k = keyword.toLowerCase();
        for (PhanCong pc : listPC) {
            if (pc.getTenNV().toLowerCase().contains(k))
                result.add(pc);
        }
        return result;
    }
}
