package phongtro;

public class MainFrame extends javax.swing.JFrame {

    MainFrame(String tenChuTro) {
        initComponents();
        GiaoDien.menu(getContentPane(), lblBrand, lblGroup, lblMode);
        lblMode.setText("Chủ trọ · " + tenChuTro);
        mo(new PnlPhong(), btnPhong);
        setMinimumSize(new java.awt.Dimension(1020, 668));
        setLocationRelativeTo(null);
    }

    private void mo(javax.swing.JPanel trang, javax.swing.JButton nut) {
        for (var b : new javax.swing.JButton[]{btnPhong,btnNguoiThue,btnHopDong,btnDienNuoc,btnHoaDon}) {
            b.setBackground(b == nut ? GiaoDien.XANH : GiaoDien.NEN);
        }
        pnlNoiDung.removeAll();
        pnlNoiDung.add(trang, java.awt.BorderLayout.CENTER);
        pnlNoiDung.revalidate();
        pnlNoiDung.repaint();
    }

    @SuppressWarnings({"unchecked","rawtypes"})
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý phòng trọ  •  Nhóm 12");
        lblBrand = new javax.swing.JLabel();
        lblBrand.setText("Nhà trọ");
        lblGroup = new javax.swing.JLabel();
        lblGroup.setText("NHÓM 12");
        btnPhong = new javax.swing.JButton();
        btnPhong.setText("01    Phòng trọ");
        btnPhong.addActionListener(this::btnPhongActionPerformed);
        btnNguoiThue = new javax.swing.JButton();
        btnNguoiThue.setText("02    Người thuê");
        btnNguoiThue.addActionListener(this::btnNguoiThueActionPerformed);
        btnHopDong = new javax.swing.JButton();
        btnHopDong.setText("03    Hợp đồng");
        btnHopDong.addActionListener(this::btnHopDongActionPerformed);
        btnDienNuoc = new javax.swing.JButton();
        btnDienNuoc.setText("04    Điện nước");
        btnDienNuoc.addActionListener(this::btnDienNuocActionPerformed);
        btnHoaDon = new javax.swing.JButton();
        btnHoaDon.setText("05    Hóa đơn");
        btnHoaDon.addActionListener(this::btnHoaDonActionPerformed);
        lblMode = new javax.swing.JLabel();
        lblMode.setText("Chủ trọ");
        btnDangXuat = new javax.swing.JButton();
        btnDangXuat.setText("Đăng xuất");
        btnDangXuat.addActionListener(this::btnDangXuatActionPerformed);
        pnlNoiDung = new javax.swing.JPanel();
        pnlNoiDung.setLayout(new java.awt.BorderLayout());
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblBrand, 170, 170, 170)
                .addComponent(lblGroup, 170, 170, 170)
                .addComponent(btnPhong, 170, 170, 170)
                .addComponent(btnNguoiThue, 170, 170, 170)
                .addComponent(btnHopDong, 170, 170, 170)
                .addComponent(btnDienNuoc, 170, 170, 170)
                .addComponent(btnHoaDon, 170, 170, 170)
                .addComponent(lblMode, 170, 170, 170)
                .addComponent(btnDangXuat, 170, 170, 170))
                .addGap(16, 16, 16)
                .addComponent(pnlNoiDung, 0, 900, 32767)));
        layout.setVerticalGroup(layout.createParallelGroup()
                .addGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGap(6, 6, 6)
                .addComponent(lblBrand, 36, 36, 36)
                .addGap(6, 6, 6)
                .addComponent(lblGroup, 24, 24, 24)
                .addGap(35, 35, 35)
                .addComponent(btnPhong, 46, 46, 46)
                .addGap(6, 6, 6)
                .addComponent(btnNguoiThue, 46, 46, 46)
                .addGap(6, 6, 6)
                .addComponent(btnHopDong, 46, 46, 46)
                .addGap(6, 6, 6)
                .addComponent(btnDienNuoc, 46, 46, 46)
                .addGap(6, 6, 6)
                .addComponent(btnHoaDon, 46, 46, 46)
                .addGap(0, 36, 32767)
                .addComponent(lblMode, 28, 28, 28)
                .addGap(6, 6, 6)
                .addComponent(btnDangXuat, 43, 43, 43)
                .addGap(18, 18, 18))
                .addComponent(pnlNoiDung, 0, 696, 32767)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhongActionPerformed
        mo(new PnlPhong(), btnPhong);
    }//GEN-LAST:event_btnPhongActionPerformed

    private void btnNguoiThueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNguoiThueActionPerformed
        mo(new PnlNguoiThue(), btnNguoiThue);
    }//GEN-LAST:event_btnNguoiThueActionPerformed

    private void btnHopDongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHopDongActionPerformed
        mo(new PnlHopDong(), btnHopDong);
    }//GEN-LAST:event_btnHopDongActionPerformed

    private void btnDienNuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDienNuocActionPerformed
        mo(new PnlDienNuoc(), btnDienNuoc);
    }//GEN-LAST:event_btnDienNuocActionPerformed

    private void btnHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHoaDonActionPerformed
        mo(new PnlHoaDon(), btnHoaDon);
    }//GEN-LAST:event_btnHoaDonActionPerformed

    private void btnDangXuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangXuatActionPerformed
        new FrmDangNhap().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnDangXuatActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblBrand;
    private javax.swing.JLabel lblGroup;
    private javax.swing.JButton btnPhong;
    private javax.swing.JButton btnNguoiThue;
    private javax.swing.JButton btnHopDong;
    private javax.swing.JButton btnDienNuoc;
    private javax.swing.JButton btnHoaDon;
    private javax.swing.JLabel lblMode;
    private javax.swing.JButton btnDangXuat;
    private javax.swing.JPanel pnlNoiDung;
    // End of variables declaration//GEN-END:variables
}
