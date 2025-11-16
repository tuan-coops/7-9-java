package controller;

import io.IOFile;
import java.util.ArrayList;
import java.util.List;
import model.DuAn;

public class QlyDuAn {

    private final String FILE_DA = "DA.DAT";
    private List<DuAn> listDA;

    public QlyDuAn() {
        listDA = new ArrayList<>();
        loadFromFile();
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        listDA = IOFile.read(FILE_DA);
        if (listDA == null) listDA = new ArrayList<>();

        int maxId = 0;
        for (DuAn d : listDA) {
            if (d.getMaDA() > maxId) maxId = d.getMaDA();
        }
        DuAn.setNextId(maxId);
    }

    public void saveToFile() {
        IOFile.write(FILE_DA, listDA);
    }

    public List<DuAn> getAll() {
        return listDA;
    }

    public DuAn add(String ten, String kieu, String kinhPhi) throws Exception {
        if (ten == null || ten.trim().isEmpty())
            throw new Exception("Tên dự án không được để trống");
        if (kieu == null || kieu.trim().isEmpty())
            throw new Exception("Kiểu dự án không được để trống");
        if (kinhPhi == null || kinhPhi.trim().isEmpty())
            throw new Exception("Kinh phí không được để trống");

        double kp;
        try {
            kp = Double.parseDouble(kinhPhi.trim());
        } catch (NumberFormatException e) {
            throw new Exception("Kinh phí phải là số");
        }
        if (kp <= 0) throw new Exception("Kinh phí phải > 0");

        DuAn d = new DuAn(ten.trim(), kieu.trim(), kp);
        listDA.add(d);
        return d;
    }

    public void update(int index, String ten, String kieu, String kp) throws Exception {
        if (index < 0 || index >= listDA.size())
            throw new Exception("Chưa chọn dự án để sửa");

        // validate
        add(ten, kieu, kp);
        listDA.remove(listDA.size() - 1);

        DuAn d = listDA.get(index);
        d.setTenDA(ten.trim());
        d.setKieuDA(kieu.trim());
        d.setTongKinhPhi(Double.parseDouble(kp.trim()));
    }
}
