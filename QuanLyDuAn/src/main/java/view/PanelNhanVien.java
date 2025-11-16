package view;

import controller.QlyNhanVien;
import controller.QlyPhanCong;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.NhanVien;

public class PanelNhanVien extends JPanel {

    private QlyNhanVien qlyNhanVien;
    private QlyPhanCong qlyPhanCong;

    private JTable table;
    private DefaultTableModel model;

    private JTextField tfTen, tfDiaChi, tfChuyenMon;

    public PanelNhanVien(QlyNhanVien qlyNhanVien, QlyPhanCong qlyPhanCong) {
        this.qlyNhanVien = qlyNhanVien;
        this.qlyPhanCong = qlyPhanCong;

        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"Mã NV", "Họ tên", "Địa chỉ", "Chuyên môn"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return c != 0;
            }
        };

        table = new JTable(model);
        loadTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);

        tfTen = new JTextField(12);
        tfDiaChi = new JTextField(12);
        tfChuyenMon = new JTextField(12);

        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("Họ tên:"), gbc);
        gbc.gridx = 1; form.add(tfTen, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(new JLabel("Địa chỉ:"), gbc);
        gbc.gridx = 1; form.add(tfDiaChi, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(new JLabel("Chuyên môn:"), gbc);
        gbc.gridx = 1; form.add(tfChuyenMon, gbc);

        JButton btThem = new JButton("Thêm");
        btThem.addActionListener(e -> themNV());

        JButton btLuu = new JButton("Ghi NV.DAT");
        btLuu.addActionListener(e -> {
            qlyNhanVien.saveToFile();
            JOptionPane.showMessageDialog(this, "Đã ghi NV.DAT");
        });

        JButton btUpdate = new JButton("Cập nhật bảng");
        btUpdate.addActionListener(e -> capNhatNV());

        gbc.gridx = 0; gbc.gridy = 3; form.add(btThem, gbc);
        gbc.gridx = 1; form.add(btLuu, gbc);
        gbc.gridx = 2; form.add(btUpdate, gbc);

        add(form, BorderLayout.SOUTH);
    }

    private void loadTable() {
        model.setRowCount(0);
        for (NhanVien nv : qlyNhanVien.getAll()) {
            model.addRow(nv.toObject());
        }
    }

    private void themNV() {
        try {
            NhanVien nv = qlyNhanVien.add(
                    tfTen.getText(),
                    tfDiaChi.getText(),
                    tfChuyenMon.getText()
            );
            model.addRow(nv.toObject());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void capNhatNV() {
        try {
            List<NhanVien> list = qlyNhanVien.getAll();
            for (int i = 0; i < list.size(); i++) {
                String ten = model.getValueAt(i, 1).toString();
                String dc = model.getValueAt(i, 2).toString();
                String cm = model.getValueAt(i, 3).toString();
                qlyNhanVien.update(i, ten, dc, cm);
            }
            qlyNhanVien.saveToFile();
            JOptionPane.showMessageDialog(this, "Đã cập nhật NV.DAT");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
