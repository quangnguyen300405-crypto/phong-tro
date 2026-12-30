package phongtro;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class PnlNguoiThue extends javax.swing.JPanel {
private final NguoiThueDAO dao = new NguoiThueDAO();

private final DefaultTableModel model = new DefaultTableModel(
    new String[]{"Mã", "Họ và tên", "Căn cước", "Điện thoại", "Địa chỉ"},
    0
) {
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
};
    public PnlNguoiThue() {
    initComponents();

    GiaoDien.trang(this, lblTitle, lblSub,
            lblList, lblTag, btnThem);

    tblDanhSach.setModel(model);
    tblDanhSach.getSelectionModel().addListSelectionListener(e -> {

    if (!e.getValueIsAdjusting()) {

        int row = tblDanhSach.getSelectedRow();

        if (row >= 0) {
            txtHoTen.setText(
                model.getValueAt(row, 1).toString()
            );

            txtCCCD.setText(
                model.getValueAt(row, 2).toString()
            );

            txtSDT.setText(
                model.getValueAt(row, 3).toString()
            );

            Object diaChi = model.getValueAt(row, 4);

            txtDiaChi.setText(
                diaChi == null ? "" : diaChi.toString()
            );
        }
    }
});
    taiDanhSach();
}
private void taiDanhSach() {
    try {
        model.setRowCount(0);

        for (Object[] dong : dao.layTatCa()) {
            model.addRow(dong);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
            this,
            "Lỗi tải danh sách: " + e.getMessage(),
            "Lỗi",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
    // Thành viên 2: Người thuê. Viết xử lý trong các hàm ActionPerformed bên dưới.

    @SuppressWarnings({"unchecked","rawtypes"})
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblTitle.setText("Người thuê");
        lblTag = new javax.swing.JLabel();
        lblTag.setText("SQL SERVER");
        lblSub = new javax.swing.JLabel();
        lblSub.setText("Hồ sơ người thuê");
        lblHoTen = new javax.swing.JLabel();
        lblHoTen.setText("Họ và tên");
        lblCCCD = new javax.swing.JLabel();
        lblCCCD.setText("Số căn cước");
        lblSDT = new javax.swing.JLabel();
        lblSDT.setText("Số điện thoại");
        lblDiaChi = new javax.swing.JLabel();
        lblDiaChi.setText("Địa chỉ");
        txtHoTen = new javax.swing.JTextField();
        txtCCCD = new javax.swing.JTextField();
        txtSDT = new javax.swing.JTextField();
        txtDiaChi = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnThem.setText("Thêm người thuê");
        btnThem.addActionListener(this::btnThemActionPerformed);
        btnSua = new javax.swing.JButton();
        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);
        btnXoa = new javax.swing.JButton();
        btnXoa.setText("Xóa");
        btnXoa.addActionListener(this::btnXoaActionPerformed);
        btnLamMoi = new javax.swing.JButton();
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);
        lblList = new javax.swing.JLabel();
        lblList.setText("Danh sách người thuê");
        lblSearch = new javax.swing.JLabel();
        lblSearch.setText("Tìm theo tên, CCCD hoặc SĐT");
        txtTimKiem = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        btnTim.setText("Tìm");
        btnTim.addActionListener(this::btnTimActionPerformed);
        btnTatCa = new javax.swing.JButton();
        btnTatCa.setText("Hiện tất cả");
        btnTatCa.addActionListener(this::btnTatCaActionPerformed);
        scroll = new javax.swing.JScrollPane();
        tblDanhSach = new javax.swing.JTable();
        tblDanhSach.setModel(new javax.swing.table.DefaultTableModel(new String[]{"Mã","Họ và tên","Căn cước","Điện thoại","Địa chỉ"}, 0));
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
                .addComponent(lblHoTen, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblCCCD, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblSDT, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblDiaChi, 0, 196, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(txtHoTen, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtCCCD, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtSDT, 0, 196, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtDiaChi, 0, 196, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(btnThem, 151, 151, 151)
                .addGap(12, 12, 12)
                .addComponent(btnSua, 84, 84, 84)
                .addGap(12, 12, 12)
                .addComponent(btnXoa, 84, 84, 84)
                .addGap(12, 12, 12)
                .addComponent(btnLamMoi, 87, 87, 87)
                .addGap(0, 0, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblList, 0, 800, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(lblSearch, 207, 207, 207)
                .addGap(12, 12, 12)
                .addComponent(txtTimKiem, 0, 320, 32767)
                .addGap(12, 12, 12)
                .addComponent(btnTim, 90, 90, 90)
                .addGap(12, 12, 12)
                .addComponent(btnTatCa, 116, 116, 116))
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
                .addComponent(lblHoTen, 21, 21, 21)
                .addComponent(lblCCCD, 21, 21, 21)
                .addComponent(lblSDT, 21, 21, 21)
                .addComponent(lblDiaChi, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(txtHoTen, 35, 35, 35)
                .addComponent(txtCCCD, 35, 35, 35)
                .addComponent(txtSDT, 35, 35, 35)
                .addComponent(txtDiaChi, 35, 35, 35))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup()
                .addComponent(btnThem, 36, 36, 36)
                .addComponent(btnSua, 36, 36, 36)
                .addComponent(btnXoa, 36, 36, 36)
                .addComponent(btnLamMoi, 36, 36, 36))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblList, 26, 26, 26))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup()
                .addComponent(lblSearch, 34, 34, 34)
                .addComponent(txtTimKiem, 34, 34, 34)
                .addComponent(btnTim, 34, 34, 34)
                .addComponent(btnTatCa, 34, 34, 34))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup()
                .addComponent(scroll, 0, 195, 32767))
                .addGap(22, 22, 22)));

    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
    String hoTen = txtHoTen.getText().trim();
    String cccd = txtCCCD.getText().trim();
    String sdt = txtSDT.getText().trim();
    String diaChi = txtDiaChi.getText().trim();

    // Kiểm tra dữ liệu bắt buộc
    if (hoTen.isEmpty() || cccd.isEmpty() || sdt.isEmpty()) {
        JOptionPane.showMessageDialog(
            this, "Vui lòng nhập đầy đủ họ tên, CCCD và SĐT!"
        );
        return;
    }

    if (hoTen.length() > 100) {
        JOptionPane.showMessageDialog(this, "Họ tên tối đa 100 ký tự!");
        return;
    }

    if (!cccd.matches("\\d{12}")) {
        JOptionPane.showMessageDialog(this, "CCCD phải có 12 chữ số!");
        return;
    }

    if (!sdt.matches("\\d{10,15}")) {
        JOptionPane.showMessageDialog(this, "SĐT phải có 10-15 chữ số!");
        return;
    }

    if (diaChi.length() > 250) {
        JOptionPane.showMessageDialog(this, "Địa chỉ tối đa 250 ký tự!");
        return;
    }

    // Lưu database
    try {
        boolean thanhCong = dao.them(
            hoTen, cccd, sdt, diaChi
        );

        if (thanhCong) {
            JOptionPane.showMessageDialog(
                this, "Thêm người thuê thành công!"
            );

            txtHoTen.setText("");
            txtCCCD.setText("");
            txtSDT.setText("");
            txtDiaChi.setText("");

            taiDanhSach();
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
            this,
            "Lỗi khi thêm người thuê:\n" + e.getMessage(),
            "Lỗi SQL",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        int row = tblDanhSach.getSelectedRow();

    if (row < 0) {
        JOptionPane.showMessageDialog(
            this, "Vui lòng chọn người thuê cần sửa!"
        );
        return;
    }

    int ma = ((Number) model.getValueAt(row, 0)).intValue();

    String hoTen = txtHoTen.getText().trim();
    String cccd = txtCCCD.getText().trim();
    String sdt = txtSDT.getText().trim();
    String diaChi = txtDiaChi.getText().trim();

    // Kiểm tra dữ liệu
    if (hoTen.isEmpty() || cccd.isEmpty() || sdt.isEmpty()) {
        JOptionPane.showMessageDialog(
            this, "Họ tên, CCCD và SĐT không được để trống!"
        );
        return;
    }

    if (hoTen.length() > 100 || diaChi.length() > 250) {
        JOptionPane.showMessageDialog(
            this, "Họ tên hoặc địa chỉ vượt quá độ dài cho phép!"
        );
        return;
    }

    if (!cccd.matches("\\d{12}")) {
        JOptionPane.showMessageDialog(
            this, "CCCD phải gồm đúng 12 chữ số!"
        );
        return;
    }

    if (!sdt.matches("\\d{10,15}")) {
        JOptionPane.showMessageDialog(
            this, "SĐT phải gồm 10-15 chữ số!"
        );
        return;
    }

    int xacNhan = JOptionPane.showConfirmDialog(
        this,
        "Bạn có chắc chắn muốn cập nhật người thuê này?",
        "Xác nhận sửa",
        JOptionPane.YES_NO_OPTION
    );

    if (xacNhan != JOptionPane.YES_OPTION) {
        return;
    }

    try {

        boolean thanhCong = dao.sua(
            ma, hoTen, cccd, sdt, diaChi
        );

        if (thanhCong) {
            JOptionPane.showMessageDialog(
                this, "Cập nhật người thuê thành công!"
            );

            taiDanhSach();
            tblDanhSach.clearSelection();

            txtHoTen.setText("");
            txtCCCD.setText("");
            txtSDT.setText("");
            txtDiaChi.setText("");

        } else {
            JOptionPane.showMessageDialog(
                this, "Không tìm thấy người thuê cần sửa!"
            );
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
            this,
            "Lỗi cập nhật:\n" + e.getMessage(),
            "Lỗi SQL",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        int row = tblDanhSach.getSelectedRow();

    if (row < 0) {
        JOptionPane.showMessageDialog(
            this, "Vui lòng chọn người thuê cần xóa!"
        );
        return;
    }

    int ma = ((Number) model.getValueAt(row, 0)).intValue();

    String hoTen = model.getValueAt(row, 1).toString();

    int xacNhan = JOptionPane.showConfirmDialog(
        this,
        "Bạn có chắc muốn xóa người thuê: " + hoTen + "?",
        "Xác nhận xóa",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE
    );

    if (xacNhan != JOptionPane.YES_OPTION) {
        return;
    }

    try {

        boolean thanhCong = dao.xoa(ma);

        if (thanhCong) {

            JOptionPane.showMessageDialog(
                this, "Xóa người thuê thành công!"
            );

            taiDanhSach();

            txtHoTen.setText("");
            txtCCCD.setText("");
            txtSDT.setText("");
            txtDiaChi.setText("");

        } else {

            JOptionPane.showMessageDialog(
                this, "Người thuê không tồn tại!"
            );
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Không thể xóa người thuê!\n" + e.getMessage(),
            "Lỗi SQL",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
         txtHoTen.setText("");
    txtCCCD.setText("");
    txtSDT.setText("");
    txtDiaChi.setText("");
    txtTimKiem.setText("");

    tblDanhSach.clearSelection();

    taiDanhSach();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
         String tuKhoa = txtTimKiem.getText().trim();

    if (tuKhoa.isEmpty()) {
        JOptionPane.showMessageDialog(
            this, "Vui lòng nhập thông tin cần tìm!"
        );
        return;
    }

    try {

        model.setRowCount(0);

        for (Object[] dong : dao.timKiem(tuKhoa)) {
            model.addRow(dong);
        }

        tblDanhSach.clearSelection();

        if (model.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                this, "Không tìm thấy người thuê phù hợp!"
            );
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Lỗi tìm kiếm:\n" + e.getMessage(),
            "Lỗi SQL",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnTimActionPerformed

    private void btnTatCaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTatCaActionPerformed
        txtTimKiem.setText("");

    tblDanhSach.clearSelection();

    taiDanhSach();
    }//GEN-LAST:event_btnTatCaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTag;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblCCCD;
    private javax.swing.JLabel lblSDT;
    private javax.swing.JLabel lblDiaChi;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtCCCD;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JLabel lblList;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JTextField txtTimKiem;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnTatCa;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tblDanhSach;
    // End of variables declaration//GEN-END:variables
}
