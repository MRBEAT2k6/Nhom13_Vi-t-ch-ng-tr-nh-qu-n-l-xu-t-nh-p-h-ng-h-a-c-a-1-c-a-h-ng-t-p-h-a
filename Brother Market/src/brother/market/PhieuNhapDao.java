package brother.market;

import java.sql.*;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;
import javax.swing.table.DefaultTableModel;

public class PhieuNhapDao {

    // --- Kiểm tra mã phiếu đã tồn tại ---
    public boolean maPhieuDaTonTai(String maPhieu) {
        String sql = "SELECT 1 FROM phieunhap WHERE ma_phieu = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieu);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }

    // --- Thêm phiếu nhập + chi tiết + cập nhật kho (có loại hàng) ---
    public boolean themPhieuNhapFull(String maPhieu, String nguoiNhap, String nhaCungCap,
                                     DefaultTableModel model) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return false;
            conn.setAutoCommit(false);

            CTPhieuNhapDAO ctDAO = new CTPhieuNhapDAO();

            // --- 1. Tính tổng tiền từ JTable ---
            double tongTien = tinhTongTien(model);
            Timestamp ngayNhap = new Timestamp(new Date().getTime());

            // --- 2. Thêm phiếu nhập ---
            String sqlPhieu = "INSERT INTO phieunhap(ma_phieu, nguoi_nhap, nha_cung_cap, tong_tien, ngay_nhap) VALUES(?,?,?,?,?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlPhieu)) {
                ps.setString(1, maPhieu);
                ps.setString(2, nguoiNhap);
                ps.setString(3, nhaCungCap);
                ps.setDouble(4, tongTien);
                ps.setTimestamp(5, ngayNhap);
                ps.executeUpdate();
            }

            // --- 3. Thêm chi tiết phiếu nhập + cập nhật kho ---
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
                double soLuong = parseSoLuong(oSoLuong.toString());
                double donGia = parseDonGia(oDonGia.toString());

                if (maHang.isEmpty() || tenHang.isEmpty() || soLuong <= 0 || donGia <= 0)
                    continue;

                // --- Lưu chi tiết phiếu nhập ---
                ctDAO.themChiTietPhieuNhap(conn, maPhieu, maHang, tenHang, soLuong, donGia,
                                           loaiHang, nhaCungCap, ngayNhap);

                // --- Cập nhật kho ---
                ctDAO.capNhatKho(conn, maHang, tenHang, loaiHang, soLuong);
            }

            conn.commit();
            System.out.println("✅ Thêm phiếu nhập thành công, tổng tiền: " + dinhDangTien(tongTien));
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
            Object oSoLuong = model.getValueAt(i, 3);
            Object oDonGia = model.getValueAt(i, 4);

            if (oSoLuong == null || oDonGia == null) continue;

            double soLuong = parseSoLuong(oSoLuong.toString());
            double donGia = parseDonGia(oDonGia.toString());

            if (soLuong <= 0 || donGia <= 0) continue;

            tongTien += soLuong * donGia;
        }

        return tongTien;
    }

    // --- Chuyển chuỗi sang số ---
    private double parseSoLuong(String input) {
        try {
            if (input == null || input.trim().isEmpty()) return 0;
            String clean = input.replaceAll("[^0-9,\\.]", "").trim();

            if (clean.contains(",") && clean.contains(".")) {
                clean = clean.replaceAll("\\.", "").replace(",", ".");
            } else if (clean.contains(",")) {
                clean = clean.replace(",", ".");
            } else {
                clean = clean.replaceAll("\\.", "");
            }

            return clean.isEmpty() ? 0 : Double.parseDouble(clean);
        } catch (Exception e) {
            return 0;
        }
    }

    private double parseDonGia(String input) {
        return parseSoLuong(input);
    }

    public String dinhDangTien(double soTien) {
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        return nf.format(soTien) + " đ";
    }
}
