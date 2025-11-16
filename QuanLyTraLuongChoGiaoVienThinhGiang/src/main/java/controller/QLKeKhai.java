package controller;

import io.IOFile;
import model.GiangVien;
import model.KeKhaiGiangDay;
import model.MonHoc;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class QLKeKhai {
    private List<KeKhaiGiangDay> dsKK;
    private final String file;

    public QLKeKhai(String file) {
        this.file = file;
        this.dsKK = IOFile.doc(file);
    }

    public List<KeKhaiGiangDay> getAll() {
        return dsKK;
    }

    public void them(KeKhaiGiangDay kk) throws IOException {
        // kiểm tra tổng tiết 1 GV không > 200
        int tongTiet = kk.getTongTiet();
        for (KeKhaiGiangDay k : dsKK) {
            if (k.getGiangVien().getMaGV() == kk.getGiangVien().getMaGV()) {
                tongTiet += k.getTongTiet();
            }
        }
        if (tongTiet > 200)
            throw new IllegalArgumentException("Tổng số tiết GV này > 200");

        dsKK.add(kk);
        IOFile.ghi(file, dsKK);
    }

    public void capNhatFile() throws IOException {
        IOFile.ghi(file, dsKK);
    }

    // sort theo họ tên GV
    public List<KeKhaiGiangDay> sortTheoTenGV() {
        return dsKK.stream()
                .sorted(Comparator.comparing(k -> k.getGiangVien().getHoTen()))
                .collect(Collectors.toList());
    }

    // sort theo số tiết mỗi môn (giảm dần)
    public List<KeKhaiGiangDay> sortTheoSoTietGiam() {
        return dsKK.stream()
                .sorted((a, b) -> Integer.compare(
                        b.getTongTiet(), a.getTongTiet()))
                .collect(Collectors.toList());
    }

    // tính bảng tiền công cho mỗi giảng viên
    public Map<GiangVien, Double> tinhTienCongTheoGV() {
        Map<GiangVien, Double> kq = new LinkedHashMap<>();
        for (KeKhaiGiangDay k : dsKK) {
            GiangVien gv = k.getGiangVien();
            double tien = k.tinhTienCong();
            kq.put(gv, kq.getOrDefault(gv, 0.0) + tien);
        }
        return kq;
    }
}
