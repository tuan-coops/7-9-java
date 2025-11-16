package controller;

import io.IOFile;
import model.GiangVien;
import java.io.IOException;
import java.util.List;

public class QLGiangVien {
    private List<GiangVien> dsGV;
    private final String file;

    public QLGiangVien(String file) {
        this.file = file;
        this.dsGV = IOFile.doc(file);

        int max = 99;
        for (GiangVien g : dsGV) {
            if (g.getMaGV() > max) max = g.getMaGV();
        }
        GiangVien.capNhatSma(max);
    }

    public List<GiangVien> getAll() {
        return dsGV;
    }

    public void them(GiangVien g) throws IOException {
        dsGV.add(g);
        IOFile.ghi(file, dsGV);
    }
}
