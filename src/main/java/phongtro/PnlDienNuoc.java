package phongtro;

public class PnlDienNuoc extends javax.swing.JPanel {

    public PnlDienNuoc() {
        initComponents();
        GiaoDien.trang(this, lblTitle, lblSub, lblList, lblTag, btnTinh);
        // Chỉ để xem bố cục. Thay bằng dữ liệu từ DAO khi làm chức năng.
        GiaoDien.bang(tblDanhSach, new String[][] {
            {"P101", "09/2026", "100", "130", "20", "24", "105.000", "60.000"},
            {"P103", "09/2026", "80", "120", "10", "15", "140.000", "75.000"},
            {"P201", "09/2026", "55", "95", "12", "18", "140.000", "90.000"}
        });
        cboNam.setEditable(true);
    }

    // Thành viên 4: Điện nước. Viết xử lý trong các hàm ActionPerformed bên dưới.

    @SuppressWarnings({"unchecked","rawtypes"})
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblTitle.setText("Điện nước");
        lblTag = new javax.swing.JLabel();
        lblTag.setText("DỮ LIỆU MẪU");
        lblSub = new javax.swing.JLabel();
        lblSub.setText("Chỉ số theo tháng");
        lblPhong = new javax.swing.JLabel();
        lblPhong.setText("Phòng đang thuê");
        lblThang = new javax.swing.JLabel();
        lblThang.setText("Tháng");
        lblNam = new javax.swing.JLabel();
        lblNam.setText("Năm");
        cboPhong = new javax.swing.JComboBox();
        cboPhong.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"P101","P103","P201"}));
        cboThang = new javax.swing.JComboBox();
        cboThang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"09","10","11","12","01","02","03","04","05","06","07","08"}));
        cboNam = new javax.swing.JComboBox();
        cboNam.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"2026","2027","2028"}));
        lblDienCu = new javax.swing.JLabel();
        lblDienCu.setText("Điện cũ (kWh)");
        lblDienMoi = new javax.swing.JLabel();
        lblDienMoi.setText("Điện mới");
        lblDonGiaDien = new javax.swing.JLabel();
        lblDonGiaDien.setText("Đơn giá (đ/kWh)");
        lblSoDien = new javax.swing.JLabel();
        lblSoDien.setText("Tiêu thụ (kWh)");
        lblTienDien = new javax.swing.JLabel();
        lblTienDien.setText("Tiền điện (đ)");
        txtDienCu = new javax.swing.JTextField();
        txtDienMoi = new javax.swing.JTextField();
        txtDonGiaDien = new javax.swing.JTextField();
        txtSoDien = new javax.swing.JTextField();
        txtSoDien.setEditable(false);
        txtTienDien = new javax.swing.JTextField();
        txtTienDien.setEditable(false);
        lblNuocCu = new javax.swing.JLabel();
        lblNuocCu.setText("Nước cũ (m³)");
        lblNuocMoi = new javax.swing.JLabel();
        lblNuocMoi.setText("Nước mới");
        lblDonGiaNuoc = new javax.swing.JLabel();
        lblDonGiaNuoc.setText("Đơn giá (đ/m³)");
        lblSoNuoc = new javax.swing.JLabel();
        lblSoNuoc.setText("Tiêu thụ (m³)");
        lblTienNuoc = new javax.swing.JLabel();
        lblTienNuoc.setText("Tiền nước (đ)");
        txtNuocCu = new javax.swing.JTextField();
        txtNuocMoi = new javax.swing.JTextField();
        txtDonGiaNuoc = new javax.swing.JTextField();
        txtSoNuoc = new javax.swing.JTextField();
        txtSoNuoc.setEditable(false);
        txtTienNuoc = new javax.swing.JTextField();
        txtTienNuoc.setEditable(false);
        btnTinh = new javax.swing.JButton();
        btnTinh.setText("Tính tiền");
        btnTinh.addActionListener(this::btnTinhActionPerformed);
        btnLuu = new javax.swing.JButton();
        btnLuu.setText("Lưu chỉ số");
        btnLuu.addActionListener(this::btnLuuActionPerformed);
        btnTim = new javax.swing.JButton();
        btnTim.setText("Tra cứu");
        btnTim.addActionListener(this::btnTimActionPerformed);
        btnLamMoi = new javax.swing.JButton();
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);
        lblList = new javax.swing.JLabel();
        lblList.setText("Lịch sử ghi chỉ số");
        scroll = new javax.swing.JScrollPane();
        tblDanhSach = new javax.swing.JTable();
        tblDanhSach.setModel(new javax.swing.table.DefaultTableModel(new String[]{"Phòng","Kỳ","Điện cũ","Điện mới","Nước cũ","Nước mới","Tiền điện","Tiền nước"}, 0));
        scroll.setViewportView(tblDanhSach);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblTitle, 0, 520, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTag, 150, 150, 150))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblSub, 0, 810, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblPhong, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblThang, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblNam, 0, 265, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(cboPhong, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(cboThang, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(cboNam, 0, 265, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblDienCu, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblDienMoi, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblDonGiaDien, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblSoDien, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTienDien, 0, 154, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(txtDienCu, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtDienMoi, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtDonGiaDien, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtSoDien, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtTienDien, 0, 154, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblNuocCu, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblNuocMoi, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblDonGiaNuoc, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblSoNuoc, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTienNuoc, 0, 154, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(txtNuocCu, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtNuocMoi, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtDonGiaNuoc, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtSoNuoc, 0, 154, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtTienNuoc, 0, 154, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(btnTinh, 103, 103, 103)
                .addGap(12, 12, 12)
                .addComponent(btnLuu, 111, 111, 111)
                .addGap(12, 12, 12)
                .addComponent(btnTim, 87, 87, 87)
                .addGap(12, 12, 12)
                .addComponent(btnLamMoi, 87, 87, 87)
                .addGap(0, 0, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblList, 0, 800, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(scroll, 0, 820, 32767)))
                .addGap(26, 26, 26)));
        layout.setVerticalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblTitle, 34, 34, 34)
                .addComponent(lblTag, 34, 34, 34))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblSub, 24, 24, 24))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblPhong, 21, 21, 21)
                .addComponent(lblThang, 21, 21, 21)
                .addComponent(lblNam, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(cboPhong, 35, 35, 35)
                .addComponent(cboThang, 35, 35, 35)
                .addComponent(cboNam, 35, 35, 35))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblDienCu, 21, 21, 21)
                .addComponent(lblDienMoi, 21, 21, 21)
                .addComponent(lblDonGiaDien, 21, 21, 21)
                .addComponent(lblSoDien, 21, 21, 21)
                .addComponent(lblTienDien, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(txtDienCu, 35, 35, 35)
                .addComponent(txtDienMoi, 35, 35, 35)
                .addComponent(txtDonGiaDien, 35, 35, 35)
                .addComponent(txtSoDien, 35, 35, 35)
                .addComponent(txtTienDien, 35, 35, 35))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblNuocCu, 21, 21, 21)
                .addComponent(lblNuocMoi, 21, 21, 21)
                .addComponent(lblDonGiaNuoc, 21, 21, 21)
                .addComponent(lblSoNuoc, 21, 21, 21)
                .addComponent(lblTienNuoc, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(txtNuocCu, 35, 35, 35)
                .addComponent(txtNuocMoi, 35, 35, 35)
                .addComponent(txtDonGiaNuoc, 35, 35, 35)
                .addComponent(txtSoNuoc, 35, 35, 35)
                .addComponent(txtTienNuoc, 35, 35, 35))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup()
                .addComponent(btnTinh, 36, 36, 36)
                .addComponent(btnLuu, 36, 36, 36)
                .addComponent(btnTim, 36, 36, 36)
                .addComponent(btnLamMoi, 36, 36, 36))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblList, 26, 26, 26))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup()
                .addComponent(scroll, 0, 195, 32767))
                .addGap(22, 22, 22)));

    }// </editor-fold>//GEN-END:initComponents

    private void btnTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTinhActionPerformed
        // TODO: Viết chức năng Tính tiền tại đây.
        GiaoDien.chuaLam(this, "Tính tiền");
    }//GEN-LAST:event_btnTinhActionPerformed

    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuActionPerformed
        // TODO: Viết chức năng Lưu chỉ số tại đây.
        GiaoDien.chuaLam(this, "Lưu chỉ số");
    }//GEN-LAST:event_btnLuuActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        // TODO: Viết chức năng Tra cứu tại đây.
        GiaoDien.chuaLam(this, "Tra cứu");
    }//GEN-LAST:event_btnTimActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO: Viết chức năng Làm mới tại đây.
        GiaoDien.chuaLam(this, "Làm mới");
    }//GEN-LAST:event_btnLamMoiActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTag;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblPhong;
    private javax.swing.JLabel lblThang;
    private javax.swing.JLabel lblNam;
    private javax.swing.JComboBox cboPhong;
    private javax.swing.JComboBox cboThang;
    private javax.swing.JComboBox cboNam;
    private javax.swing.JLabel lblDienCu;
    private javax.swing.JLabel lblDienMoi;
    private javax.swing.JLabel lblDonGiaDien;
    private javax.swing.JLabel lblSoDien;
    private javax.swing.JLabel lblTienDien;
    private javax.swing.JTextField txtDienCu;
    private javax.swing.JTextField txtDienMoi;
    private javax.swing.JTextField txtDonGiaDien;
    private javax.swing.JTextField txtSoDien;
    private javax.swing.JTextField txtTienDien;
    private javax.swing.JLabel lblNuocCu;
    private javax.swing.JLabel lblNuocMoi;
    private javax.swing.JLabel lblDonGiaNuoc;
    private javax.swing.JLabel lblSoNuoc;
    private javax.swing.JLabel lblTienNuoc;
    private javax.swing.JTextField txtNuocCu;
    private javax.swing.JTextField txtNuocMoi;
    private javax.swing.JTextField txtDonGiaNuoc;
    private javax.swing.JTextField txtSoNuoc;
    private javax.swing.JTextField txtTienNuoc;
    private javax.swing.JButton btnTinh;
    private javax.swing.JButton btnLuu;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JLabel lblList;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tblDanhSach;
    // End of variables declaration//GEN-END:variables
}
