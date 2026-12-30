package phongtro;

public class PnlHoaDon extends javax.swing.JPanel {

    public PnlHoaDon() {
        initComponents();
        GiaoDien.trang(this, lblTitle, lblSub, lblList, lblTag, btnXem);
        // Chỉ để xem bố cục. Thay bằng dữ liệu từ DAO khi làm chức năng.
        GiaoDien.bang(tblDanhSach, new String[][] {
            {"P101", "09/2026", "Nguyễn An", "2.000.000", "105.000", "60.000", "2.165.000", "Chưa thanh toán", "—"},
            {"P103", "09/2026", "Lê Minh", "2.000.000", "140.000", "75.000", "2.215.000", "Đã thanh toán", "30/09/2026"}
        });
        cboNam.setEditable(true);
    }

    // Thành viên 5: Hóa đơn. Viết xử lý trong các hàm ActionPerformed bên dưới.

    @SuppressWarnings({"unchecked","rawtypes"})
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblTitle.setText("Hóa đơn");
        lblTag = new javax.swing.JLabel();
        lblTag.setText("DỮ LIỆU MẪU");
        lblSub = new javax.swing.JLabel();
        lblSub.setText("Lập hóa đơn và thu tiền");
        lblPhong = new javax.swing.JLabel();
        lblPhong.setText("Phòng");
        lblThang = new javax.swing.JLabel();
        lblThang.setText("Tháng");
        lblNam = new javax.swing.JLabel();
        lblNam.setText("Năm");
        lblTrangThai = new javax.swing.JLabel();
        lblTrangThai.setText("Thanh toán");
        cboPhong = new javax.swing.JComboBox();
        cboPhong.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Tất cả","P101","P103","P201"}));
        cboThang = new javax.swing.JComboBox();
        cboThang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"09","10","11","12","01","02","03","04","05","06","07","08"}));
        cboNam = new javax.swing.JComboBox();
        cboNam.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"2026","2027","2028"}));
        cboTrangThai = new javax.swing.JComboBox();
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Tất cả","Chưa thanh toán","Đã thanh toán"}));
        lblTienPhong = new javax.swing.JLabel();
        lblTienPhong.setText("Tiền phòng (đ)");
        lblTienDien = new javax.swing.JLabel();
        lblTienDien.setText("Tiền điện (đ)");
        lblTienNuoc = new javax.swing.JLabel();
        lblTienNuoc.setText("Tiền nước (đ)");
        lblTongTien = new javax.swing.JLabel();
        lblTongTien.setText("Tổng cộng (đ)");
        txtTienPhong = new javax.swing.JTextField();
        txtTienPhong.setEditable(false);
        txtTienDien = new javax.swing.JTextField();
        txtTienDien.setEditable(false);
        txtTienNuoc = new javax.swing.JTextField();
        txtTienNuoc.setEditable(false);
        txtTongTien = new javax.swing.JTextField();
        txtTongTien.setEditable(false);
        btnXem = new javax.swing.JButton();
        btnXem.setText("Xem trước");
        btnXem.addActionListener(this::btnXemActionPerformed);
        btnLap = new javax.swing.JButton();
        btnLap.setText("Lập hóa đơn");
        btnLap.addActionListener(this::btnLapActionPerformed);
        btnThu = new javax.swing.JButton();
        btnThu.setText("Xác nhận thu tiền");
        btnThu.addActionListener(this::btnThuActionPerformed);
        btnLoc = new javax.swing.JButton();
        btnLoc.setText("Lọc");
        btnLoc.addActionListener(this::btnLocActionPerformed);
        btnLamMoi = new javax.swing.JButton();
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);
        lblList = new javax.swing.JLabel();
        lblList.setText("Danh sách hóa đơn");
        scroll = new javax.swing.JScrollPane();
        tblDanhSach = new javax.swing.JTable();
        tblDanhSach.setModel(new javax.swing.table.DefaultTableModel(new String[]{"Phòng","Kỳ","Người thuê","Tiền phòng","Điện","Nước","Tổng tiền","Trạng thái","Ngày thu"}, 0));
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
                .addComponent(lblPhong, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblThang, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblNam, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTrangThai, 0, 196, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(cboPhong, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(cboThang, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(cboNam, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(cboTrangThai, 0, 196, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblTienPhong, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTienDien, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTienNuoc, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTongTien, 0, 196, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(txtTienPhong, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtTienDien, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtTienNuoc, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtTongTien, 0, 196, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(btnXem, 103, 103, 103)
                .addGap(12, 12, 12)
                .addComponent(btnLap, 119, 119, 119)
                .addGap(12, 12, 12)
                .addComponent(btnThu, 167, 167, 167)
                .addGap(12, 12, 12)
                .addComponent(btnLoc, 84, 84, 84)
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
                .addComponent(lblNam, 21, 21, 21)
                .addComponent(lblTrangThai, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(cboPhong, 35, 35, 35)
                .addComponent(cboThang, 35, 35, 35)
                .addComponent(cboNam, 35, 35, 35)
                .addComponent(cboTrangThai, 35, 35, 35))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblTienPhong, 21, 21, 21)
                .addComponent(lblTienDien, 21, 21, 21)
                .addComponent(lblTienNuoc, 21, 21, 21)
                .addComponent(lblTongTien, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(txtTienPhong, 35, 35, 35)
                .addComponent(txtTienDien, 35, 35, 35)
                .addComponent(txtTienNuoc, 35, 35, 35)
                .addComponent(txtTongTien, 35, 35, 35))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup()
                .addComponent(btnXem, 36, 36, 36)
                .addComponent(btnLap, 36, 36, 36)
                .addComponent(btnThu, 36, 36, 36)
                .addComponent(btnLoc, 36, 36, 36)
                .addComponent(btnLamMoi, 36, 36, 36))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblList, 26, 26, 26))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup()
                .addComponent(scroll, 0, 195, 32767))
                .addGap(22, 22, 22)));

    }// </editor-fold>//GEN-END:initComponents

    private void btnXemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXemActionPerformed
        // TODO: Viết chức năng Xem trước tại đây.
        GiaoDien.chuaLam(this, "Xem trước");
    }//GEN-LAST:event_btnXemActionPerformed

    private void btnLapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLapActionPerformed
        // TODO: Viết chức năng Lập hóa đơn tại đây.
        GiaoDien.chuaLam(this, "Lập hóa đơn");
    }//GEN-LAST:event_btnLapActionPerformed

    private void btnThuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThuActionPerformed
        // TODO: Viết chức năng Xác nhận thu tiền tại đây.
        GiaoDien.chuaLam(this, "Xác nhận thu tiền");
    }//GEN-LAST:event_btnThuActionPerformed

    private void btnLocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocActionPerformed
        // TODO: Viết chức năng Lọc tại đây.
        GiaoDien.chuaLam(this, "Lọc");
    }//GEN-LAST:event_btnLocActionPerformed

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
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JComboBox cboPhong;
    private javax.swing.JComboBox cboThang;
    private javax.swing.JComboBox cboNam;
    private javax.swing.JComboBox cboTrangThai;
    private javax.swing.JLabel lblTienPhong;
    private javax.swing.JLabel lblTienDien;
    private javax.swing.JLabel lblTienNuoc;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JTextField txtTienPhong;
    private javax.swing.JTextField txtTienDien;
    private javax.swing.JTextField txtTienNuoc;
    private javax.swing.JTextField txtTongTien;
    private javax.swing.JButton btnXem;
    private javax.swing.JButton btnLap;
    private javax.swing.JButton btnThu;
    private javax.swing.JButton btnLoc;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JLabel lblList;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tblDanhSach;
    // End of variables declaration//GEN-END:variables
}
