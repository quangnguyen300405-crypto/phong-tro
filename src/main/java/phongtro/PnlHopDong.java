package phongtro;

public class PnlHopDong extends javax.swing.JPanel {

    public PnlHopDong() {
        initComponents();
        GiaoDien.trang(this, lblTitle, lblSub, lblList, lblTag, btnTao);
        // Chỉ để xem bố cục. Thay bằng dữ liệu từ DAO khi làm chức năng.
        GiaoDien.bang(tblDanhSach, new String[][] {
            {"01", "P101", "Nguyễn An", "01/09/2026", "—", "2.000.000", "2.000.000"},
            {"02", "P103", "Lê Minh", "05/09/2026", "—", "2.000.000", "1.000.000"},
            {"03", "P201", "Trần Hà", "08/09/2026", "—", "2.500.000", "2.500.000"}
        });
    }

    // Thành viên 3: Hợp đồng. Viết xử lý trong các hàm ActionPerformed bên dưới.

    @SuppressWarnings({"unchecked","rawtypes"})
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblTitle.setText("Hợp đồng");
        lblTag = new javax.swing.JLabel();
        lblTag.setText("DỮ LIỆU MẪU");
        lblSub = new javax.swing.JLabel();
        lblSub.setText("Thông tin hợp đồng");
        lblPhong = new javax.swing.JLabel();
        lblPhong.setText("Phòng trống");
        lblNguoiThue = new javax.swing.JLabel();
        lblNguoiThue.setText("Người thuê");
        lblNgayBatDau = new javax.swing.JLabel();
        lblNgayBatDau.setText("Ngày bắt đầu (dd/MM/yyyy)");
        cboPhong = new javax.swing.JComboBox();
        cboPhong.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Chọn phòng","P102","P202"}));
        cboNguoiThue = new javax.swing.JComboBox();
        cboNguoiThue.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Chọn người thuê","Nguyễn An","Lê Minh","Trần Hà"}));
        txtNgayBatDau = new javax.swing.JTextField();
        lblGiaThue = new javax.swing.JLabel();
        lblGiaThue.setText("Giá thuê (đ/tháng)");
        lblTienCoc = new javax.swing.JLabel();
        lblTienCoc.setText("Tiền cọc (đ)");
        lblNgayKetThuc = new javax.swing.JLabel();
        lblNgayKetThuc.setText("Ngày trả (dd/MM/yyyy)");
        txtGiaThue = new javax.swing.JTextField();
        txtTienCoc = new javax.swing.JTextField();
        txtNgayKetThuc = new javax.swing.JTextField();
        btnTao = new javax.swing.JButton();
        btnTao.setText("Tạo hợp đồng");
        btnTao.addActionListener(this::btnTaoActionPerformed);
        btnKetThuc = new javax.swing.JButton();
        btnKetThuc.setText("Kết thúc hợp đồng");
        btnKetThuc.addActionListener(this::btnKetThucActionPerformed);
        btnLamMoi = new javax.swing.JButton();
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);
        lblList = new javax.swing.JLabel();
        lblList.setText("Danh sách hợp đồng");
        scroll = new javax.swing.JScrollPane();
        tblDanhSach = new javax.swing.JTable();
        tblDanhSach.setModel(new javax.swing.table.DefaultTableModel(new String[]{"Mã HĐ","Phòng","Người thuê","Ngày bắt đầu","Ngày trả","Giá thuê","Tiền cọc"}, 0));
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
                .addComponent(lblNguoiThue, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblNgayBatDau, 0, 265, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(cboPhong, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(cboNguoiThue, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtNgayBatDau, 0, 265, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblGiaThue, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTienCoc, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblNgayKetThuc, 0, 265, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(txtGiaThue, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtTienCoc, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtNgayKetThuc, 0, 265, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(btnTao, 127, 127, 127)
                .addGap(12, 12, 12)
                .addComponent(btnKetThuc, 167, 167, 167)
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
                .addComponent(lblNguoiThue, 21, 21, 21)
                .addComponent(lblNgayBatDau, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(cboPhong, 35, 35, 35)
                .addComponent(cboNguoiThue, 35, 35, 35)
                .addComponent(txtNgayBatDau, 35, 35, 35))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblGiaThue, 21, 21, 21)
                .addComponent(lblTienCoc, 21, 21, 21)
                .addComponent(lblNgayKetThuc, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(txtGiaThue, 35, 35, 35)
                .addComponent(txtTienCoc, 35, 35, 35)
                .addComponent(txtNgayKetThuc, 35, 35, 35))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup()
                .addComponent(btnTao, 36, 36, 36)
                .addComponent(btnKetThuc, 36, 36, 36)
                .addComponent(btnLamMoi, 36, 36, 36))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblList, 26, 26, 26))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup()
                .addComponent(scroll, 0, 195, 32767))
                .addGap(22, 22, 22)));

    }// </editor-fold>//GEN-END:initComponents

    private void btnTaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTaoActionPerformed
        // TODO: Viết chức năng Tạo hợp đồng tại đây.
        GiaoDien.chuaLam(this, "Tạo hợp đồng");
    }//GEN-LAST:event_btnTaoActionPerformed

    private void btnKetThucActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKetThucActionPerformed
        // TODO: Viết chức năng Kết thúc hợp đồng tại đây.
        GiaoDien.chuaLam(this, "Kết thúc hợp đồng");
    }//GEN-LAST:event_btnKetThucActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO: Viết chức năng Làm mới tại đây.
        GiaoDien.chuaLam(this, "Làm mới");
    }//GEN-LAST:event_btnLamMoiActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTag;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblPhong;
    private javax.swing.JLabel lblNguoiThue;
    private javax.swing.JLabel lblNgayBatDau;
    private javax.swing.JComboBox cboPhong;
    private javax.swing.JComboBox cboNguoiThue;
    private javax.swing.JTextField txtNgayBatDau;
    private javax.swing.JLabel lblGiaThue;
    private javax.swing.JLabel lblTienCoc;
    private javax.swing.JLabel lblNgayKetThuc;
    private javax.swing.JTextField txtGiaThue;
    private javax.swing.JTextField txtTienCoc;
    private javax.swing.JTextField txtNgayKetThuc;
    private javax.swing.JButton btnTao;
    private javax.swing.JButton btnKetThuc;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JLabel lblList;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tblDanhSach;
    // End of variables declaration//GEN-END:variables
}
