package brother.market;

import java.sql.*;
import java.text.NumberFormat;
import java.util.*;
import javax.swing.table.DefaultTableModel;
import java.util.Date;
import java.sql.Timestamp;


public class PhieuXuatDao {

    // --- Kiểm tra mã phiếu đã tồn tại ---
    public boolean maPhieuDaTonTai(String maPhieu) {
        String sql = "SELECT 1 FROM phieuxuat WHERE ma_phieu = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieu);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }

    // --- Thêm phiếu xuất + chi tiết + cập nhật kho ---
    public boolean themPhieuXuatFull(String maPhieu, String nguoiXuat, String khachHang,
                                     String sdt, String diaChi, DefaultTableModel model) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return false;
            conn.setAutoCommit(false);

            CTPhieuXuatDAO ctDAO = new CTPhieuXuatDAO();
            Timestamp ngayXuat = new Timestamp(new Date().getTime());
            double tongTien = tinhTongTien(model);

            // --- Thêm vào bảng phieuxuat ---
            String sqlPhieu = "INSERT INTO phieuxuat(ma_phieu, nguoi_xuat, khach_hang, sdt, dia_chi, tong_tien, ngay_xuat) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlPhieu)) {
                ps.setString(1, maPhieu);
                ps.setString(2, nguoiXuat);
                ps.setString(3, khachHang);
                ps.setString(4, sdt);
                ps.setString(5, diaChi);
                ps.setDouble(6, tongTien);
                ps.setTimestamp(7, ngayXuat);
                ps.executeUpdate();
            }

            // --- Duyệt từng hàng của JTable ---
            for (int i = 0; i < model.getRowCount(); i++) {
                Object oMaHang = model.getValueAt(i, 0);
                Object oTenHang = model.getValueAt(i, 1);
                Object oLoaiHang = model.getValueAt(i, 2);
                Object oSoLuong = model.getValueAt(i, 3);
                Object oDonGia = model.getValueAt(i, 4);

                if (oMaHang == null || oTenHang == null || oSoLuong == null || oDonGia == null)
                    continue;

                String maHang = oMaHang.toString().trim();
                String tenHang = oTenHang.toString().trim();
                String loaiHang = oLoaiHang != null ? oLoaiHang.toString().trim() : "";
                int soLuong = (int) parseNumber(oSoLuong.toString());
                double donGia = parseNumber(oDonGia.toString());

                // --- Ghi chi tiết phiếu xuất ---
                ctDAO.themChiTietPhieuXuat(conn, maPhieu, maHang, tenHang, loaiHang,
                                           soLuong, donGia, khachHang, ngayXuat);

                // --- Cập nhật kho ---
                ctDAO.capNhatKho(conn, maHang, tenHang, loaiHang, soLuong);
            }

            conn.commit();
            System.out.println("✅ Thêm phiếu xuất thành công, tổng tiền: " + dinhDangTien(tongTien));
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }

    // --- Tính tổng tiền từ JTable ---
    public double tinhTongTien(DefaultTableModel model) {
        double tongTien = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            double soLuong = parseNumber(String.valueOf(model.getValueAt(i, 3)));
            double donGia = parseNumber(String.valueOf(model.getValueAt(i, 4)));
            tongTien += soLuong * donGia;
        }
        return tongTien;
    }

    // --- Chuyển chuỗi thành số ---
    private double parseNumber(String input) {
        try {
            return Double.parseDouble(input.replaceAll("[^0-9.]", ""));
        } catch (Exception e) {
            return 0;
        }
    }

    // --- Định dạng tiền ---
    public String dinhDangTien(double soTien) {
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        return nf.format(soTien) + " đ";
    }
}
