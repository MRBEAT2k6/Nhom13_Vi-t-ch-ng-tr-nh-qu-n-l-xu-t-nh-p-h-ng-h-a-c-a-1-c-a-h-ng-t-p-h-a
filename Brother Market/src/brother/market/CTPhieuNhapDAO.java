package brother.market;

import java.sql.*;

public class CTPhieuNhapDAO {

    // --- Thêm chi tiết phiếu nhập (có loaiHang) ---
    public void themChiTietPhieuNhap(Connection conn, String maPhieu, String maHang, String tenHang,
                                     double soLuong, double donGia,
                                     String loaiHang, String nhaCungCap, Timestamp ngayNhap) throws SQLException {

        double thanhTien = soLuong * donGia;

        String sql = "INSERT INTO ctphieunhap(ma_phieu, ma_hang, ten_hang, loai_hang, so_luong, don_gia, thanh_tien, nha_cung_cap, ngay_nhap) "
                   + "VALUES(?,?,?,?,?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieu);
            ps.setString(2, maHang);
            ps.setString(3, tenHang);
            ps.setString(4, loaiHang); // lưu loại hàng
            ps.setDouble(5, soLuong);
            ps.setDouble(6, donGia);
            ps.setDouble(7, thanhTien);
            ps.setString(8, nhaCungCap);
            ps.setTimestamp(9, ngayNhap);
            ps.executeUpdate();
        }
    }

    // --- Cập nhật kho sau khi nhập hàng (có loaiHang) ---
    public void capNhatKho(Connection conn, String maHang, String tenHang, String loaiHang, double soLuongNhap) throws SQLException {
        String sqlCheck = "SELECT so_luong FROM kho WHERE ma_hang = ?";
        try (PreparedStatement ps = conn.prepareStatement(sqlCheck)) {
            ps.setString(1, maHang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Hàng đã có -> cộng dồn số lượng và cập nhật loại hàng
                    double soLuongCu = rs.getDouble("so_luong");
                    double soLuongMoi = soLuongCu + soLuongNhap;

                    String sqlUpdate = "UPDATE kho SET so_luong = ?, loai_hang = ? WHERE ma_hang = ?";
                    try (PreparedStatement ps2 = conn.prepareStatement(sqlUpdate)) {
                        ps2.setDouble(1, soLuongMoi);
                        ps2.setString(2, loaiHang);
                        ps2.setString(3, maHang);
                        ps2.executeUpdate();
                    }
                } else {
                    // Hàng mới -> thêm mới vào kho với loại hàng
                    String sqlInsert = "INSERT INTO kho(ma_hang, ten_hang, loai_hang, so_luong) VALUES(?,?,?,?)";
                    try (PreparedStatement ps2 = conn.prepareStatement(sqlInsert)) {
                        ps2.setString(1, maHang);
                        ps2.setString(2, tenHang);
                        ps2.setString(3, loaiHang);
                        ps2.setDouble(4, soLuongNhap);
                        ps2.executeUpdate();
                    }
                }
            }
        }
    }
}
