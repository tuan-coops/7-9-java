package view;

import controller.QlyDuAn;
import controller.QlyPhanCong;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.DuAn;

public class PanelDuAn extends JPanel {

    private QlyDuAn qlyDuAn;
    private QlyPhanCong qlyPhanCong;

    private DefaultTableModel model;
    private JTable table;

    private JTextField tfTenDA, tfKinhPhi;
    private JComboBox<String> cbKieu;

    public PanelDuAn(QlyDuAn qlyDuAn, QlyPhanCong qlyPhanCong) {
        this.qlyDuAn = qlyDuAn;
        this.qlyPhanCong = qlyPhanCong;

        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"Mã DA", "Tên DA", "Kiểu", "Kinh phí"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return c != 0;
            }
        };

        table = new JTable(model);
        loadTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // FORM
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        tfTenDA = new JTextField(12);
        tfKinhPhi = new JTextField(8);
        cbKieu = new JComboBox<>(new String[]{"Nhỏ", "Trung bình", "Lớn"});

        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("Tên DA:"), gbc);
        gbc.gridx = 1; form.add(tfTenDA, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(new JLabel("Kiểu:"), gbc);
        gbc.gridx = 1; form.add(cbKieu, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(new JLabel("Kinh phí:"), gbc);
        gbc.gridx = 1; form.add(tfKinhPhi, gbc);

        JButton btThem = new JButton("Thêm");
        btThem.addActionListener(e -> themDuAn());

        JButton btLuu = new JButton("Ghi file");
        btLuu.addActionListener(e -> {
            qlyDuAn.saveToFile();
            JOptionPane.showMessageDialog(this, "Đã ghi DA.DAT");
        });

        JButton btUpdate = new JButton("Cập nhật bảng");
        btUpdate.addActionListener(e -> capNhatDuAn());

        gbc.gridx = 0; gbc.gridy = 3; form.add(btThem, gbc);
        gbc.gridx = 1; form.add(btLuu, gbc);
        gbc.gridx = 2; form.add(btUpdate, gbc);

        add(form, BorderLayout.SOUTH);
    }

    private void loadTable() {
        model.setRowCount(0);
        for (DuAn d : qlyDuAn.getAll()) {
            model.addRow(d.toObject());
        }
    }

    private void themDuAn() {
        try {
            DuAn d = qlyDuAn.add(
                    tfTenDA.getText(),
                    (String) cbKieu.getSelectedItem(),
                    tfKinhPhi.getText()
            );
            model.addRow(d.toObject());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void capNhatDuAn() {
        try {
            List<DuAn> list = qlyDuAn.getAll();
            for (int i = 0; i < list.size(); i++) {
                String ten = model.getValueAt(i, 1).toString();
                String kieu = model.getValueAt(i, 2).toString();
                String kp = model.getValueAt(i, 3).toString();

                qlyDuAn.update(i, ten, kieu, kp);
            }
            qlyDuAn.saveToFile();
            JOptionPane.showMessageDialog(this, "Đã cập nhật DA.DAT");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
