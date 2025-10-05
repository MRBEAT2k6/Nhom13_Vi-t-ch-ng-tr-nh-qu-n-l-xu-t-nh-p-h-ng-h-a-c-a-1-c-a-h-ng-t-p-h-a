package brother.market;

import brother.market.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class HangHoaDao {

    /**
     * Load toàn bộ dữ liệu hàng hóa lên JTable
     */
    public void loadHangHoaTable(JTable table) {
        String sql = "SELECT ma_hang, ten_hang, don_gia, loai_hang FROM hang_hoa";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0); // Xóa dữ liệu cũ

            while (rs.next()) {
                Object[] row = {
                    rs.getString("ma_hang"),
                    rs.getString("ten_hang"),
                    rs.getDouble("don_gia"),
                    rs.getString("loai_hang")
                };
                model.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Thêm hàng hóa mới
     */
    public boolean themHangHoa(String maHang, String tenHang, double donGia, String loai) {
        String sql = "INSERT INTO hang_hoa(ma_hang, ten_hang, don_gia, loai_hang) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maHang);
            ps.setString(2, tenHang);
            ps.setDouble(3, donGia);
            ps.setString(4, loai);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Xóa hàng hóa theo mã
     */
    public boolean xoaHangHoa(String maHang) {
        String sql = "DELETE FROM hang_hoa WHERE ma_hang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, maHang);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi khi xóa hàng hóa: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Sửa hàng hóa theo mã
     */
    public boolean suaHangHoa(String maHang, String tenHang, double donGia, String loaiHang) {
        String sql = "UPDATE hang_hoa SET ten_hang=?, don_gia=?, loai_hang=? WHERE ma_hang=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, tenHang);
            pst.setDouble(2, donGia);
            pst.setString(3, loaiHang);
            pst.setString(4, maHang);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<String> getLoaiHang() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT ten_loai FROM loai_hang";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(rs.getString("ten_loai"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public ResultSet getAllHangHoa() throws SQLException {
        Connection conn = DatabaseConnection.getConnection(); // hoặc cách bạn mở kết nối
        String sql = "SELECT MaHang, TenHang, LoaiHang, GiaNhap FROM HangHoa";
        PreparedStatement ps = conn.prepareStatement(sql);
        return ps.executeQuery();
    }
}
