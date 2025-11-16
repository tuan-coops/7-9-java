package controller;

public class QlyApp {

    private QlyDuAn qlyDa;
    private QlyNhanVien qlyNv;
    private QlyPhanCong qlyPc;

    public QlyApp() {
        qlyDa = new QlyDuAn();
        qlyNv = new QlyNhanVien();
        qlyPc = new QlyPhanCong(qlyNv.getAll(), qlyDa.getAll());
    }

    public QlyDuAn duAn() { return qlyDa; }
    public QlyNhanVien nhanVien() { return qlyNv; }
    public QlyPhanCong phanCong() { return qlyPc; }
}
