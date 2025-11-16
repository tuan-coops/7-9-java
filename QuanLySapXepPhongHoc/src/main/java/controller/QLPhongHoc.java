package controller;

import io.IOFile;
import java.util.ArrayList;
import java.util.List;
import model.PhongHoc;

public class QLPhongHoc {

    private final String FILE_PH = "PH.DAT";
    private List<PhongHoc> list;

    public QLPhongHoc() {
        list = new ArrayList<>();
        loadFromFile();
    }

    public void loadFromFile() {
        list = IOFile.read(FILE_PH);
        if (list == null) list = new ArrayList<>();

        int maxId = 0;
        for (PhongHoc p : list) {
            if (p.getMaPhong() > maxId) maxId = p.getMaPhong();
        }
        PhongHoc.setNextId(maxId);
    }

    public void saveToFile() {
        IOFile.write(FILE_PH, list);
    }

    public List<PhongHoc> getAll() {
        return list;
    }

    public PhongHoc add(String ten, String soGheStr, String kieuPhong) throws Exception {
        if (ten == null || ten.trim().isEmpty())
            throw new Exception("Tên phòng không được để trống");
        if (soGheStr == null || soGheStr.trim().isEmpty())
            throw new Exception("Số ghế không được để trống");
        if (kieuPhong == null || kieuPhong.trim().isEmpty())
            throw new Exception("Kiểu phòng không được để trống");

        int soGhe;
        try {
            soGhe = Integer.parseInt(soGheStr.trim());
        } catch (NumberFormatException e) {
            throw new Exception("Số ghế phải là số nguyên");
        }
        if (soGhe <= 0) throw new Exception("Số ghế phải > 0");

        PhongHoc p = new PhongHoc(ten.trim(), soGhe, kieuPhong.trim());
        list.add(p);
        return p;
    }

    public void update(int index, String ten, String soGheStr, String kieuPhong) throws Exception {
        if (index < 0 || index >= list.size())
            throw new Exception("Chưa chọn phòng để sửa");

        // validate
        add(ten, soGheStr, kieuPhong);
        list.remove(list.size() - 1);

        PhongHoc p = list.get(index);
        p.setTenPhong(ten.trim());
        p.setSoGhe(Integer.parseInt(soGheStr.trim()));
        p.setKieuPhong(kieuPhong.trim());
    }
}
