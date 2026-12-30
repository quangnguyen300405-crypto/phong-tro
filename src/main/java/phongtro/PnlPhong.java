package phongtro;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PnlPhong extends javax.swing.JPanel {

    public PnlPhong() {
        initComponents();
        GiaoDien.trang(this, lblTitle, lblSub, lblList, lblTag, btnThem);
        GiaoDien.bang(tblDanhSach, new String[0][0]);
        tblDanhSach.getSelectionModel().addListSelectionListener(e -> chonPhong());
        txtTimKiem.addActionListener(e -> btnTim.doClick());
        taiPhong("");
    }

    // 1. Đọc danh sách. Từ khóa rỗng sẽ lấy tất cả phòng.
    // Hợp đồng chưa có ngày kết thúc nghĩa là phòng đang được thuê.
    private void taiPhong(String tuKhoa) {
        String sql = """
            SELECT p.MaPhong, p.TenPhong, p.GiaPhong, h.MaHD
            FROM dbo.Phong p
            LEFT JOIN dbo.HopDong h
              ON p.MaPhong = h.MaPhong AND h.NgayKetThuc IS NULL
            WHERE p.TenPhong LIKE ?
            ORDER BY p.MaPhong
            """;
        DefaultTableModel bang = (DefaultTableModel) tblDanhSach.getModel();
        lamMoi();
        bang.setRowCount(0);
        try (Connection cn = KetNoi.mo(); PreparedStatement ps = cn.prepareStatement(sql)) {
            // Ví dụ tìm 10 thì mẫu %10% khớp cả P101 và P102.
            ps.setNString(1, "%" + tuKhoa + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // LEFT JOIN giữ cả phòng không có hợp đồng đang thuê.
                String trangThai = "Trống";
                if (rs.getObject("MaHD") != null) {
                    trangThai = "Đang thuê";
                }
                int ma = rs.getInt("MaPhong");
                String ten = rs.getString("TenPhong");
                long gia = rs.getLong("GiaPhong");
                bang.addRow(new Object[]{ma, ten, gia, trangThai});
            }
            lblList.setText("Danh sách phòng (" + bang.getRowCount() + ")");
        } catch (SQLException ex) {
            lblList.setText("Chưa tải được danh sách phòng");
            baoLoi(ex);
        }
    }

    // 2. Cột 0 là mã, cột 1 là tên, cột 2 là giá, cột 3 là trạng thái.
    private void chonPhong() {
        int dong = tblDanhSach.getSelectedRow();
        if (dong == -1) return;
        txtTenPhong.setText(tblDanhSach.getValueAt(dong, 1).toString());
        txtGiaPhong.setText(tblDanhSach.getValueAt(dong, 2).toString());
        txtTrangThai.setText(tblDanhSach.getValueAt(dong, 3).toString());
    }

    private void lamMoi() {
        tblDanhSach.clearSelection();
        txtTenPhong.setText("");
        txtGiaPhong.setText("");
        txtTrangThai.setText("");
    }

    // 3. Dùng chung cho hai nút Thêm và Sửa.
    private boolean hopLe() {
        String ten = txtTenPhong.getText().trim();
        String gia = txtGiaPhong.getText().trim();
        if (ten.isBlank() || ten.length() > 30) {
            JOptionPane.showMessageDialog(this, "Nhập tên phòng từ 1 đến 30 ký tự.");
            return false;
        }
        // Chỉ đổi sang số sau khi biết ô giá chứa từ 1 đến 15 chữ số.
        if (!gia.matches("[0-9]{1,15}") || Long.parseLong(gia) == 0) {
            JOptionPane.showMessageDialog(this, "Nhập giá nguyên dương, tối đa 15 chữ số. Ví dụ 2000000.");
            return false;
        }
        return true;
    }

    private void baoLoi(SQLException ex) {
        String loi = ex.getMessage();
        if (ex.getErrorCode() == 2627 || ex.getErrorCode() == 2601)
            loi = "Tên phòng đã tồn tại.";
        if (ex.getErrorCode() == 547)
            loi = "Không thể xóa phòng đã có hợp đồng.";
        JOptionPane.showMessageDialog(this, loi);
    }

    private void hienTatCa() {
        txtTimKiem.setText("");
        taiPhong("");
    }

    @SuppressWarnings({"unchecked","rawtypes"})
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblTitle.setText("Phòng trọ");
        lblTag = new javax.swing.JLabel();
        lblTag.setText("SQL SERVER");
        lblSub = new javax.swing.JLabel();
        lblSub.setText("Thông tin phòng");
        lblTenPhong = new javax.swing.JLabel();
        lblTenPhong.setText("Tên phòng");
        lblGiaPhong = new javax.swing.JLabel();
        lblGiaPhong.setText("Giá thuê (đồng/tháng)");
        lblTrangThai = new javax.swing.JLabel();
        lblTrangThai.setText("Trạng thái");
        txtTenPhong = new javax.swing.JTextField();
        txtGiaPhong = new javax.swing.JTextField();
        txtTrangThai = new javax.swing.JTextField();
        txtTrangThai.setEditable(false);
        btnThem = new javax.swing.JButton();
        btnThem.setText("Thêm phòng");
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
        lblList.setText("Danh sách phòng");
        lblSearch = new javax.swing.JLabel();
        lblSearch.setText("Tìm theo tên phòng");
        txtTimKiem = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        btnTim.setText("Tìm");
        btnTim.addActionListener(this::btnTimActionPerformed);
        btnTatCa = new javax.swing.JButton();
        btnTatCa.setText("Hiện tất cả");
        btnTatCa.addActionListener(this::btnTatCaActionPerformed);
        scroll = new javax.swing.JScrollPane();
        tblDanhSach = new javax.swing.JTable();
        tblDanhSach.setModel(new javax.swing.table.DefaultTableModel(new String[]{"Mã phòng","Tên phòng","Giá thuê (đ/tháng)","Trạng thái"}, 0));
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
                .addComponent(lblTenPhong, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblGiaPhong, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(lblTrangThai, 0, 265, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(txtTenPhong, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtGiaPhong, 0, 265, 32767)
                .addGap(12, 12, 12)
                .addComponent(txtTrangThai, 0, 265, 32767))
                .addGroup(layout.createSequentialGroup()
                .addComponent(btnThem, 111, 111, 111)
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
                .addComponent(lblSearch, 145, 145, 145)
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
                .addComponent(lblTenPhong, 21, 21, 21)
                .addComponent(lblGiaPhong, 21, 21, 21)
                .addComponent(lblTrangThai, 21, 21, 21))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup()
                .addComponent(txtTenPhong, 35, 35, 35)
                .addComponent(txtGiaPhong, 35, 35, 35)
                .addComponent(txtTrangThai, 35, 35, 35))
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
        if (!hopLe()) return;
        // Hai dấu ? lần lượt nhận tên và giá. SQL Server tự tạo mã phòng.
        String sql = "INSERT INTO dbo.Phong(TenPhong, GiaPhong) VALUES (?, ?)";
        try (Connection cn = KetNoi.mo(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setNString(1, txtTenPhong.getText().trim());
            ps.setLong(2, Long.parseLong(txtGiaPhong.getText().trim()));
            ps.executeUpdate();
            hienTatCa();
        } catch (SQLException ex) {
            baoLoi(ex);
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        int dong = tblDanhSach.getSelectedRow();
        if (dong == -1) {
            JOptionPane.showMessageDialog(this, "Chọn phòng cần sửa.");
            return;
        }
        if (!hopLe()) return;
        // Dùng mã phòng để sửa đúng dòng, kể cả khi đổi tên.
        int ma = (int) tblDanhSach.getValueAt(dong, 0);
        String sql = "UPDATE dbo.Phong SET TenPhong = ?, GiaPhong = ? WHERE MaPhong = ?";
        try (Connection cn = KetNoi.mo(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setNString(1, txtTenPhong.getText().trim());
            ps.setLong(2, Long.parseLong(txtGiaPhong.getText().trim()));
            ps.setInt(3, ma);
            if (ps.executeUpdate() == 0)
                JOptionPane.showMessageDialog(this, "Phòng này không còn tồn tại.");
            hienTatCa();
        } catch (SQLException ex) {
            baoLoi(ex);
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        int dong = tblDanhSach.getSelectedRow();
        if (dong == -1) {
            JOptionPane.showMessageDialog(this, "Chọn phòng cần xóa.");
            return;
        }
        int ma = (int) tblDanhSach.getValueAt(dong, 0);
        String ten = tblDanhSach.getValueAt(dong, 1).toString();
        int chon = JOptionPane.showConfirmDialog(this, "Xóa phòng " + ten + "?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) return;

        // Khóa ngoại trong bảng HopDong chặn xóa phòng từng có hợp đồng.
        String sql = "DELETE FROM dbo.Phong WHERE MaPhong = ?";
        try (Connection cn = KetNoi.mo(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, ma);
            if (ps.executeUpdate() == 0)
                JOptionPane.showMessageDialog(this, "Phòng này không còn tồn tại.");
            hienTatCa();
        } catch (SQLException ex) {
            baoLoi(ex);
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        lamMoi();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        taiPhong(txtTimKiem.getText().trim());
    }//GEN-LAST:event_btnTimActionPerformed

    private void btnTatCaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTatCaActionPerformed
        hienTatCa();
    }//GEN-LAST:event_btnTatCaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTag;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTenPhong;
    private javax.swing.JLabel lblGiaPhong;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JTextField txtTenPhong;
    private javax.swing.JTextField txtGiaPhong;
    private javax.swing.JTextField txtTrangThai;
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

