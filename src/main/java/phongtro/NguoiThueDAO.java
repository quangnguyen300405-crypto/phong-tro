
package phongtro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NguoiThueDAO {

    // Thêm người thuê
    public boolean them(String hoTen, String cccd,
                        String sdt, String diaChi)
            throws SQLException {

        String sql = """
            INSERT INTO dbo.NguoiThue
                (HoTen, CCCD, SDT, DiaChi)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection cn = KetNoi.mo();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setNString(1, hoTen);
            ps.setString(2, cccd);
            ps.setString(3, sdt);

            if (diaChi == null || diaChi.isBlank()) {
                ps.setNull(4, java.sql.Types.NVARCHAR);
            } else {
                ps.setNString(4, diaChi);
            }

            return ps.executeUpdate() == 1;
        }
    }

    // Lấy toàn bộ người thuê
    public List<Object[]> layTatCa() throws SQLException {

        List<Object[]> danhSach = new ArrayList<>();

        String sql = """
            SELECT MaNguoiThue, HoTen, CCCD, SDT, DiaChi
            FROM dbo.NguoiThue
            ORDER BY MaNguoiThue
            """;

        try (Connection cn = KetNoi.mo();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Object[] dong = {
                    rs.getInt("MaNguoiThue"),
                    rs.getString("HoTen"),
                    rs.getString("CCCD"),
                    rs.getString("SDT"),
                    rs.getString("DiaChi")
                };

                danhSach.add(dong);
            }
        }

        return danhSach;
    }

    // Sửa người thuê
    public boolean sua(int ma, String hoTen, String cccd,
                       String sdt, String diaChi)
            throws SQLException {

        String sql = """
            UPDATE dbo.NguoiThue
            SET HoTen = ?, CCCD = ?, SDT = ?, DiaChi = ?
            WHERE MaNguoiThue = ?
            """;

        try (Connection cn = KetNoi.mo();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setNString(1, hoTen);
            ps.setString(2, cccd);
            ps.setString(3, sdt);

            if (diaChi == null || diaChi.isBlank()) {
                ps.setNull(4, java.sql.Types.NVARCHAR);
            } else {
                ps.setNString(4, diaChi);
            }

            ps.setInt(5, ma);

            return ps.executeUpdate() == 1;
        }
    }

    // Xóa người thuê
    public boolean xoa(int ma) throws SQLException {

        String sql = """
            DELETE FROM dbo.NguoiThue
            WHERE MaNguoiThue = ?
            """;

        try (Connection cn = KetNoi.mo();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, ma);

            return ps.executeUpdate() == 1;
        }
    }

    // Tìm theo họ tên, CCCD hoặc số điện thoại
    public List<Object[]> timKiem(String tuKhoa)
            throws SQLException {

        List<Object[]> danhSach = new ArrayList<>();

        String sql = """
            SELECT MaNguoiThue, HoTen, CCCD, SDT, DiaChi
            FROM dbo.NguoiThue
            WHERE HoTen LIKE ?
               OR CCCD LIKE ?
               OR SDT LIKE ?
            ORDER BY MaNguoiThue
            """;

        try (Connection cn = KetNoi.mo();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            String key = "%" + tuKhoa + "%";

            ps.setNString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Object[] dong = {
                        rs.getInt("MaNguoiThue"),
                        rs.getString("HoTen"),
                        rs.getString("CCCD"),
                        rs.getString("SDT"),
                        rs.getString("DiaChi")
                    };

                    danhSach.add(dong);
                }
            }
        }

        return danhSach;
    }
}
