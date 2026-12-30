package phongtro;

public class FrmDangNhap extends javax.swing.JFrame {

    public FrmDangNhap() {
        initComponents();
        GiaoDien.dangNhap(getContentPane(), lblTitle, lblGroup, lblNote, btnDangNhap);
        kyTuChe = txtMatKhau.getEchoChar();
        getRootPane().setDefaultButton(btnDangNhap);

        setResizable(false);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            GiaoDien.khoiTao();
            new FrmDangNhap().setVisible(true);
        });
    }

    private char kyTuChe;

    private void cheMatKhau() {
        txtMatKhau.setEchoChar(kyTuChe);
        btnHienMatKhau.setText("Hiện mật khẩu");
    }

    private void dangNhap() {
        // 1. Đọc hai ô nhập.
        String ten = txtTaiKhoan.getText().trim();
        String matKhau = new String(txtMatKhau.getPassword());
        if (ten.isEmpty() || matKhau.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Hãy nhập tên và mật khẩu.");
            return;
        }

        // 2. Tìm mật khẩu mẫu theo tên đăng nhập.
        String sql = "SELECT MatKhau FROM dbo.TaiKhoan WHERE TenDangNhap = ?";
        try (java.sql.Connection cn = KetNoi.mo();
             java.sql.PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ten);
            java.sql.ResultSet rs = ps.executeQuery();

            // 3. Nếu có tài khoản và đúng mật khẩu thì mở màn hình chính.
            if (rs.next() && matKhau.equals(rs.getString("MatKhau"))) {
                new MainFrame(ten).setVisible(true);
                dispose();
            } else {
                txtMatKhau.setText("");
                cheMatKhau();
                javax.swing.JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu.");
                txtMatKhau.requestFocusInWindow();
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Lỗi SQL Server. " + ex.getMessage());
        }
    }

    @SuppressWarnings({"unchecked","rawtypes"})
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý phòng trọ  •  Nhóm 12");
        lblGroup = new javax.swing.JLabel();
        lblGroup.setText("QUẢN LÝ PHÒNG TRỌ     /     NHÓM 12");
        lblTitle = new javax.swing.JLabel();
        lblTitle.setText("Đăng nhập chủ trọ");
        lblUser = new javax.swing.JLabel();
        lblUser.setText("Tên đăng nhập");
        txtTaiKhoan = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        lblPass.setText("Mật khẩu");
        txtMatKhau = new javax.swing.JPasswordField();
        btnDangNhap = new javax.swing.JButton();
        btnDangNhap.setText("Đăng nhập");
        btnDangNhap.addActionListener(this::btnDangNhapActionPerformed);
        btnHienMatKhau = new javax.swing.JButton();
        btnHienMatKhau.setText("Hiện mật khẩu");
        btnHienMatKhau.addActionListener(this::btnHienMatKhauActionPerformed);
        lblNote = new javax.swing.JLabel();
        lblNote.setText("Chỉ dành cho chủ trọ.");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblGroup, 370, 370, 370)
                .addComponent(lblTitle, 370, 370, 370)
                .addComponent(lblUser, 370, 370, 370)
                .addComponent(txtTaiKhoan, 370, 370, 370)
                .addComponent(lblPass, 370, 370, 370)
                .addComponent(txtMatKhau, 370, 370, 370)
                .addComponent(btnDangNhap, 370, 370, 370)
                .addComponent(btnHienMatKhau, 370, 370, 370)
                .addComponent(lblNote, 370, 370, 370))
                .addGap(42, 42, 42)));
        layout.setVerticalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(lblGroup, 23, 23, 23)
                .addGap(12, 12, 12)
                .addComponent(lblTitle, 46, 46, 46)
                .addGap(22, 22, 22)
                .addComponent(lblUser, 22, 22, 22)
                .addGap(4, 4, 4)
                .addComponent(txtTaiKhoan, 40, 40, 40)
                .addGap(14, 14, 14)
                .addComponent(lblPass, 22, 22, 22)
                .addGap(4, 4, 4)
                .addComponent(txtMatKhau, 40, 40, 40)
                .addGap(24, 24, 24)
                .addComponent(btnDangNhap, 43, 43, 43)
                .addGap(10, 10, 10)
                .addComponent(btnHienMatKhau, 40, 40, 40)
                .addGap(10, 10, 10)
                .addComponent(lblNote, 23, 23, 23)
                .addGap(25, 25, 25)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDangNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangNhapActionPerformed
        dangNhap();
    }//GEN-LAST:event_btnDangNhapActionPerformed

    private void btnHienMatKhauActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHienMatKhauActionPerformed
        if (txtMatKhau.echoCharIsSet()) {
            txtMatKhau.setEchoChar('\0');
            btnHienMatKhau.setText("Ẩn mật khẩu");
        } else {
            cheMatKhau();
        }
        txtMatKhau.requestFocusInWindow();
    }//GEN-LAST:event_btnHienMatKhauActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblGroup;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUser;
    private javax.swing.JTextField txtTaiKhoan;
    private javax.swing.JLabel lblPass;
    private javax.swing.JPasswordField txtMatKhau;
    private javax.swing.JButton btnDangNhap;
    private javax.swing.JButton btnHienMatKhau;
    private javax.swing.JLabel lblNote;
    // End of variables declaration//GEN-END:variables
}

