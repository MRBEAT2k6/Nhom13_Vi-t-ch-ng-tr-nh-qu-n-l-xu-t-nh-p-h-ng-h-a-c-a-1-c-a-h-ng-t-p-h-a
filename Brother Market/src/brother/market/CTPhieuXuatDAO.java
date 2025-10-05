package brother.market;

import java.sql.*;

public class CTPhieuXuatDAO {

    // --- Thêm chi tiết phiếu xuất ---
    public void themChiTietPhieuXuat(Connection conn, String maPhieu, String maHang, String tenHang,
                                     String loaiHang, int soLuong, double donGia,
                                     String khachHang, Timestamp ngayXuat) throws SQLException {

        double thanhTien = soLuong * donGia;

        String sql = "INSERT INTO ctphieuxuat(ma_phieu, ma_hang, ten_hang, loai_hang, so_luong, don_gia, thanh_tien, khach_hang, ngay_xuat) "
                   + "VALUES(?,?,?,?,?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieu);
            ps.setString(2, maHang);
            ps.setString(3, tenHang);
            ps.setString(4, loaiHang);
            ps.setInt(5, soLuong);
            ps.setDouble(6, donGia);
            ps.setDouble(7, thanhTien);
            ps.setString(8, khachHang);
            ps.setTimestamp(9, ngayXuat);
            ps.executeUpdate();
        }
    }

    // --- Cập nhật kho: trừ hàng khi xuất ---
    public void capNhatKho(Connection conn, String maHang, String tenHang, String loaiHang, int soLuongXuat) throws SQLException {
        String sqlCheck = "SELECT so_luong FROM kho WHERE ma_hang = ?";
        try (PreparedStatement ps = conn.prepareStatement(sqlCheck)) {
            ps.setString(1, maHang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int soLuongCu = rs.getInt("so_luong");
                    int soLuongMoi = soLuongCu - soLuongXuat;
                    if (soLuongMoi < 0) soLuongMoi = 0; // tránh âm kho

                    String sqlUpdate = "UPDATE kho SET so_luong = ?, loai_hang = ? WHERE ma_hang = ?";
                    try (PreparedStatement ps2 = conn.prepareStatement(sqlUpdate)) {
                        ps2.setInt(1, soLuongMoi);
                        ps2.setString(2, loaiHang);
                        ps2.setString(3, maHang);
                        ps2.executeUpdate();
                    }
                } else {
                    // Hàng chưa có -> thêm mới (dạng trừ kho âm)
                    String sqlInsert = "INSERT INTO kho(ma_hang, ten_hang, loai_hang, so_luong) VALUES(?,?,?,?)";
                    try (PreparedStatement ps2 = conn.prepareStatement(sqlInsert)) {
                        ps2.setString(1, maHang);
                        ps2.setString(2, tenHang);
                        ps2.setString(3, loaiHang);
                        ps2.setInt(4, 0);
                        ps2.executeUpdate();
                    }
                }
            }
        }
    }
}
