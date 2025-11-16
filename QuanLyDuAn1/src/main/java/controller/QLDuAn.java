package controller;

import io.IOFile;
import model.DuAn;
import java.io.IOException;
import java.util.List;

public class QLDuAn {
    private List<DuAn> ds;
    private final String file;

    public QLDuAn(String file) {
        this.file = file;
        this.ds = IOFile.doc(file);

        int max = 9999;
        for (DuAn d : ds) if (d.getMaDA() > max) max = d.getMaDA();
        DuAn.capNhatSma(max);
    }

    public List<DuAn> getAll() {
        return ds;
    }

    public void them(DuAn d) throws IOException {
        ds.add(d);
        IOFile.ghi(file, ds);
    }
}
