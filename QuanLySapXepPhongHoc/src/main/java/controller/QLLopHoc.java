package controller;

import io.IOFile;
import java.util.ArrayList;
import java.util.List;
import model.LopHoc;

public class QLLopHoc {

    private final String FILE_LOP = "LOP.DAT";
    private List<LopHoc> list;

    public QLLopHoc() {
        list = new ArrayList<>();
        loadFromFile();
    }

    public void loadFromFile() {
        list = IOFile.read(FILE_LOP);
        if (list == null) list = new ArrayList<>();

        int maxId = 0;
        for (LopHoc l : list) {
            if (l.getMaLop() > maxId) maxId = l.getMaLop();
        }
        LopHoc.setNextId(maxId);
    }

    public void saveToFile() {
        IOFile.write(FILE_LOP, list);
    }

    public List<LopHoc> getAll() {
        return list;
    }

    public LopHoc add(String ten, String soSVStr) throws Exception {
        if (ten == null || ten.trim().isEmpty())
            throw new Exception("Tên lớp không được để trống");
        if (soSVStr == null || soSVStr.trim().isEmpty())
            throw new Exception("Số sinh viên không được để trống");

        int soSV;
        try {
            soSV = Integer.parseInt(soSVStr.trim());
        } catch (NumberFormatException e) {
            throw new Exception("Số sinh viên phải là số nguyên");
        }
        if (soSV <= 0) throw new Exception("Số sinh viên phải > 0");

        LopHoc l = new LopHoc(ten.trim(), soSV);
        list.add(l);
        return l;
    }

    public void update(int index, String ten, String soSVStr) throws Exception {
        if (index < 0 || index >= list.size())
            throw new Exception("Chưa chọn lớp để sửa");

        add(ten, soSVStr);
        list.remove(list.size() - 1);

        LopHoc l = list.get(index);
        l.setTenLop(ten.trim());
        l.setSoSinhVien(Integer.parseInt(soSVStr.trim()));
    }
}
