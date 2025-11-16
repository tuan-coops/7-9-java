package controller;

import io.IOFile;
import model.DuAn;
import model.NhanVien;
import model.PhanCong;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class QLPhanCong {
    private List<PhanCong> ds;
    private final String file;

    public QLPhanCong(String file) {
        this.file = file;
        this.ds = IOFile.doc(file);
    }

    public List<PhanCong> getAll() {
        return ds;
    }

    public void them(PhanCong p) throws IOException {
        // không cho 1 nhân viên tham gia cùng 1 dự án với 2 vị trí khác nhau
        for (PhanCong x : ds) {
            if (x.getNhanVien().getMaNV() == p.getNhanVien().getMaNV()
                    && x.getDuAn().getMaDA() == p.getDuAn().getMaDA()) {
                throw new IllegalArgumentException(
                        "Nhân viên này đã được phân công vào dự án này rồi!");
            }
        }
        ds.add(p);
        IOFile.ghi(file, ds);
    }

    public void save() throws IOException {
        IOFile.ghi(file, ds);
    }

    public List<PhanCong> sortTheoTenNV() {
        return ds.stream()
                .sorted(Comparator.comparing(p -> p.getNhanVien().getHoTen()))
                .collect(Collectors.toList());
    }

    public List<PhanCong> sortTheoSoNgayDesc() {
        return ds.stream()
                .sorted((a, b) -> Integer.compare(
                        b.getSoNgayThamGia(), a.getSoNgayThamGia()))
                .collect(Collectors.toList());
    }

    public List<PhanCong> timTheoTenNV(String tuKhoa) {
        String key = tuKhoa.toLowerCase();
        return ds.stream()
                .filter(p -> p.getNhanVien().getHoTen().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }
}
