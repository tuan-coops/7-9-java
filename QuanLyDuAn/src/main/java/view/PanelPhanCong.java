package view;

import controller.QlyDuAn;
import controller.QlyNhanVien;
import controller.QlyPhanCong;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.DuAn;
import model.NhanVien;
import model.PhanCong;

public class PanelPhanCong extends JPanel {

    private QlyDuAn qlyDuAn;
    private QlyNhanVien qlyNhanVien;
    private QlyPhanCong qlyPhanCong;

    private DefaultTableModel model;
    private JTable table;

    private JComboBox<NhanVien> cbNV;
    private JComboBox<DuAn> cbDA;
    private JTextField tfSoNgay, tfViTri, tfSearch;

    public PanelPhanCong(QlyDuAn qlyDuAn, QlyNhanVien qlyNhanVien, QlyPhanCong qlyPhanCong) {
        this.qlyDuAn = qlyDuAn;
        this.qlyNhanVien = qlyNhanVien;
        this.qlyPhanCong = qlyPhanCong;

        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new String[]{"Mã NV", "Tên NV", "Mã DA", "Tên DA", "Số ngày", "Vị trí"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return c == 4 || c == 5;
            }
        };

        table = new JTable(model);
        loadTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);

        cbNV = new JComboBox<>();
        cbDA = new JComboBox<>();
        reloadCombos();

        tfSoNgay = new JTextField(8);
        tfViTri = new JTextField(12);
        tfSearch = new JTextField(12);

        int row = 0;

        gbc.gridx = 0; gbc.gridy = row; form.add(new JLabel("Nhân viên:"), gbc);
        gbc.gridx = 1; form.add(cbNV, gbc);

        gbc.gridx = 2; form.add(new JLabel("Dự án:"), gbc);
        gbc.gridx = 3; form.add(cbDA, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row; form.add(new JLabel("Số ngày:"), gbc);
        gbc.gridx = 1; form.add(tfSoNgay, gbc);

        gbc.gridx = 2; form.add(new JLabel("Vị trí:"), gbc);
        gbc.gridx = 3; form.add(tfViTri, gbc);

        JButton btThem = new JButton("Thêm");
        btThem.addActionListener(e -> themPC());
        JButton btLuu = new JButton("Ghi file");
        btLuu.addActionListener(e -> {
            qlyPhanCong.saveToFile();
            JOptionPane.showMessageDialog(this, "Đã ghi PHANCONG.DAT");
        });
        JButton btUpdate = new JButton("Cập nhật bảng");
        btUpdate.addActionListener(e -> capNhatPC());

        row++;
        gbc.gridx = 0; gbc.gridy = row; form.add(btThem, gbc);
        gbc.gridx = 1; form.add(btLuu, gbc);
        gbc.gridx = 2; form.add(btUpdate, gbc);

        // SORT & SEARCH
        JButton btSortTen = new JButton("Sắp xếp theo tên");
        btSortTen.addActionListener(e -> {
            qlyPhanCong.sortByTenNV();
            loadTable();
        });

        JButton btSortNgay = new JButton("Ngày ↓");
        btSortNgay.addActionListener(e -> {
            qlyPhanCong.sortBySoNgayDesc();
            loadTable();
        });

        JButton btSearch = new JButton("Tìm");
        btSearch.addActionListener(e -> timPC());

        row++;
        gbc.gridx = 0; gbc.gridy = row; form.add(btSortTen, gbc);
        gbc.gridx = 1; form.add(btSortNgay, gbc);
        gbc.gridx = 2; form.add(new JLabel("Từ khóa:"), gbc);
        gbc.gridx = 3; form.add(tfSearch, gbc);
        gbc.gridx = 4; form.add(btSearch, gbc);

        add(form, BorderLayout.SOUTH);
    }

    private void loadTable() {
        model.setRowCount(0);
        for (PhanCong pc : qlyPhanCong.getAll()) {
            model.addRow(pc.toObject());
        }
    }

    public void reloadCombos() {
        cbNV.removeAllItems();
        for (NhanVien nv : qlyNhanVien.getAll()) {
            cbNV.addItem(nv);
        }

        cbDA.removeAllItems();
        for (DuAn da : qlyDuAn.getAll()) {
            cbDA.addItem(da);
        }
    }

    private void themPC() {
        try {
            NhanVien nv = (NhanVien) cbNV.getSelectedItem();
            DuAn da = (DuAn) cbDA.getSelectedItem();

            PhanCong pc = qlyPhanCong.add(
                    nv, da, tfSoNgay.getText(), tfViTri.getText()
            );
            model.addRow(pc.toObject());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void capNhatPC() {
        try {
            List<PhanCong> list = qlyPhanCong.getAll();
            for (int i = 0; i < list.size(); i++) {
                String soN = model.getValueAt(i, 4).toString();
                String vt = model.getValueAt(i, 5).toString();

                int soNgay = Integer.parseInt(soN.trim());
                list.get(i).setSoNgay(soNgay);
                list.get(i).setViTri(vt.trim());
            }

            qlyPhanCong.saveToFile();
            JOptionPane.showMessageDialog(this, "Đã cập nhật PHANCONG.DAT");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void timPC() {
        String key = tfSearch.getText();
        List<PhanCong> result = qlyPhanCong.search(key);

        model.setRowCount(0);
        for (PhanCong pc : result) {
            model.addRow(pc.toObject());
        }
    }
}
