package controller;

import io.IOFile;
import model.MonHoc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class QLMonHoc {
    private List<MonHoc> dsMon;
    private final String file;

    public QLMonHoc(String file) {
        this.file = file;
        this.dsMon = IOFile.doc(file);

        // cập nhật lại sma
        int max = 99;
        for (MonHoc m : dsMon) {
            if (m.getMaMon() > max) max = m.getMaMon();
        }
        MonHoc.capNhatSma(max);
    }

    public List<MonHoc> getAll() {
        return dsMon;
    }

    public void them(MonHoc m) throws IOException {
        dsMon.add(m);
        IOFile.ghi(file, dsMon);
    }
}
