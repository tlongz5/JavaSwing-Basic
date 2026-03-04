import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

public class FormSinhVien extends JFrame {

    // TAB 1
    JTextField txtMa1, txtTen1, txtDonVi, txtTroCap, txtDiem1;
    JButton btnLuu1;

    // TAB 2
    JTextField txtMa2, txtTen2, txtHocPhi, txtDiem2;
    JButton btnLuu2;

    public FormSinhVien() {
        setTitle("Quản lý sinh viên");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.add("Sinh viên Mật mã", tabMatMa());
        tabbedPane.add("Sinh viên An toàn", tabAnToan());

        add(tabbedPane);
        setVisible(true);
    }

    // ================= TAB MẬT MÃ =================
    JPanel tabMatMa() {
        JPanel p = new JPanel(new GridLayout(6, 2));

        txtMa1 = new JTextField();
        txtTen1 = new JTextField();
        txtDonVi = new JTextField();
        txtTroCap = new JTextField();
        txtDiem1 = new JTextField();
        btnLuu1 = new JButton("Lưu");

        p.add(new JLabel("Mã SV")); p.add(txtMa1);
        p.add(new JLabel("Họ tên")); p.add(txtTen1);
        p.add(new JLabel("Đơn vị")); p.add(txtDonVi);
        p.add(new JLabel("Trợ cấp")); p.add(txtTroCap);
        p.add(new JLabel("Điểm TB")); p.add(txtDiem1);
        p.add(btnLuu1);

        btnLuu1.addActionListener(e -> luuMatMa());

        return p;
    }

    // ================= TAB AN TOÀN =================
    JPanel tabAnToan() {
        JPanel p = new JPanel(new GridLayout(5, 2));

        txtMa2 = new JTextField();
        txtTen2 = new JTextField();
        txtHocPhi = new JTextField();
        txtDiem2 = new JTextField();
        btnLuu2 = new JButton("Lưu");

        p.add(new JLabel("Mã SV")); p.add(txtMa2);
        p.add(new JLabel("Họ tên")); p.add(txtTen2);
        p.add(new JLabel("Học phí")); p.add(txtHocPhi);
        p.add(new JLabel("Điểm TB")); p.add(txtDiem2);
        p.add(btnLuu2);

        btnLuu2.addActionListener(e -> luuAnToan());

        return p;
    }

    // ================= LƯU FILE =================
    void luuMatMa() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("svmm.dat", true))) {

            SinhVienMatMa sv = new SinhVienMatMa(
                    txtMa1.getText(),
                    txtTen1.getText(),
                    "Nam",
                    new Date(),
                    Double.parseDouble(txtDiem1.getText()),
                    Double.parseDouble(txtDonVi.getText()),
                    Double.parseDouble(txtTroCap.getText())
            );

            oos.writeObject(sv);
            JOptionPane.showMessageDialog(this, "Lưu SV Mật mã thành công");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi lưu file");
        }
    }

    void luuAnToan() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("svat.dat", true))) {

            SinhVienAnToan sv = new SinhVienAnToan(
                    txtMa2.getText(),
                    txtTen2.getText(),
                    "Nữ",
                    new Date(),
                    Double.parseDouble(txtDiem2.getText()),
                    Double.parseDouble(txtHocPhi.getText())
            );

            oos.writeObject(sv);
            JOptionPane.showMessageDialog(this, "Lưu SV An toàn thành công");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi lưu file");
        }
    }

    public static void main(String[] args) {
        new FormSinhVien();
    }
}
