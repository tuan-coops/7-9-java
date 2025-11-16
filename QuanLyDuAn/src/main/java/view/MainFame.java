package view;

import javax.swing.*;
import controller.QlyDuAn;
import controller.QlyNhanVien;
import controller.QlyPhanCong;

public class MainFame extends JFrame {

    private QlyDuAn qlyDuAn;
    private QlyNhanVien qlyNhanVien;
    private QlyPhanCong qlyPhanCong;

    public MainFame() {
        setTitle("Quản lý dự án");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        qlyDuAn = new QlyDuAn();
        qlyNhanVien = new QlyNhanVien();
        qlyPhanCong = new QlyPhanCong(
                qlyNhanVien.getAll(),
                qlyDuAn.getAll()
        );

        JTabbedPane tab = new JTabbedPane();

        tab.add("Dự án", new PanelDuAn(qlyDuAn, qlyPhanCong));
        tab.add("Nhân viên", new PanelNhanVien(qlyNhanVien, qlyPhanCong));
        tab.add("Phân công", new PanelPhanCong(qlyDuAn, qlyNhanVien, qlyPhanCong));

        add(tab);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFame().setVisible(true);
        });
    }
}
