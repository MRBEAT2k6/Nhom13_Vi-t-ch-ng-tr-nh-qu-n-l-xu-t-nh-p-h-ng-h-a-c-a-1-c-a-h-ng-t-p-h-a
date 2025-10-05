/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package brother.market;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class KhoDAO {
    public void capNhatKho(String maHang, String tenHang, int soLuongMoi) {
        String checkSql = "SELECT so_luong FROM kho WHERE ma_hang = ?";
        String insertSql = "INSERT INTO kho (ma_hang, ten_hang, so_luong) VALUES (?, ?, ?)";
        String updateSql = "UPDATE kho SET so_luong = so_luong + ? WHERE ma_hang = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement checkPs = conn.prepareStatement(checkSql);
            checkPs.setString(1, maHang);
            ResultSet rs = checkPs.executeQuery();

            if(rs.next()) {
                PreparedStatement updatePs = conn.prepareStatement(updateSql);
                updatePs.setInt(1, soLuongMoi);
                updatePs.setString(2, maHang);
                updatePs.executeUpdate();
            } else {
                PreparedStatement insertPs = conn.prepareStatement(insertSql);
                insertPs.setString(1, maHang);
                insertPs.setString(2, tenHang);
                insertPs.setInt(3, soLuongMoi);
                insertPs.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}