package controller;

import io.IOFile;
import model.NhanVien;
import java.io.IOException;
import java.util.List;

public class QLNhanVien {
    private List<NhanVien> ds;
    private final String file;

    public QLNhanVien(String file) {
        this.file = file;
        this.ds = IOFile.doc(file);

        int max = 9999;
        for (NhanVien n : ds) if (n.getMaNV() > max) max = n.getMaNV();
        NhanVien.capNhatSma(max);
    }

    public List<NhanVien> getAll() {
        return ds;
    }

    public void them(NhanVien n) throws IOException {
        ds.add(n);
        IOFile.ghi(file, ds);
    }
}
