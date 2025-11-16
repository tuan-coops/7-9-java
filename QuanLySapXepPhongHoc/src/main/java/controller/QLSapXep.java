package controller;

import io.IOFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import model.LopHoc;
import model.PhongHoc;
import model.SapXep;

public class QLSapXep {

    private final String FILE_SX = "BANGSX.DAT";

    private List<SapXep> list;
    private List<PhongHoc> dsPhong;
    private List<LopHoc> dsLop;

    public QLSapXep(List<PhongHoc> dsPhong, List<LopHoc> dsLop) {
        this.dsPhong = dsPhong;
        this.dsLop = dsLop;
        list = new ArrayList<>();
        loadFromFile();
    }

    public void loadFromFile() {
        list = IOFile.read(FILE_SX);
        if (list == null) list = new ArrayList<>();
    }

    public void saveToFile() {
        IOFile.write(FILE_SX, list);
    }

    public List<SapXep> getAll() {
        return list;
    }

    public SapXep add(PhongHoc p, LopHoc l, String kipHoc) throws Exception {
        if (p == null) throw new Exception("Chưa chọn phòng");
        if (l == null) throw new Exception("Chưa chọn lớp");
        if (kipHoc == null || kipHoc.trim().isEmpty())
            throw new Exception("Kíp học không được để trống");

        // Ràng buộc: số ghế >= số sinh viên
        if (p.getSoGhe() < l.getSoSinhVien())
            throw new Exception("Không thể xếp lớp " + l.getTenLop()
                    + " vào phòng " + p.getTenPhong()
                    + " (số ghế < số sinh viên)");

        SapXep sx = new SapXep(
                p.getMaPhong(), p.getTenPhong(),
                l.getMaLop(), l.getTenLop(),
                kipHoc.trim()
        );
        list.add(sx);
        return sx;
    }

    public void sortByTenLop() {
        Collections.sort(list, Comparator.comparing(SapXep::getTenLop));
    }

    public void sortByKipHoc() {
        Collections.sort(list, Comparator.comparing(SapXep::getKipHoc));
    }

    public List<SapXep> searchByPhong(String key) {
        List<SapXep> res = new ArrayList<>();
        if (key == null) return res;
        String k = key.toLowerCase();
        for (SapXep s : list) {
            if (s.getTenPhong().toLowerCase().contains(k)) {
                res.add(s);
            }
        }
        return res;
    }
}
