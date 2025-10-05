package brother.market;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO quản lý Account
 */
public class AccountDAO {

    /**
     * Đăng nhập
     * @param username
     * @param password
     * @return Account nếu đăng nhập thành công, null nếu thất bại
     */
    public Account login(String username, String password) {
        String sql = "SELECT * FROM taikhoan WHERE username=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, username);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String dbPassword = rs.getString("password");
                    if (password.equals(dbPassword)) { // so sánh plaintext
                        return new Account(
                                rs.getInt("id"),
                                rs.getString("username"),
                                dbPassword,
                                rs.getString("role"),
                                rs.getString("hoten"),
                                rs.getString("sdt"),
                                rs.getString("diachi")
                        );
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi login: " + e.getMessage());
        }
        return null;
    }

    /**
     * Lấy tất cả account (không bao gồm password)
     */
    public List<Account> getAll() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT id, username, role, hoten, sdt, diachi FROM taikhoan ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Account acc = new Account();
                acc.setId(rs.getInt("id"));
                acc.setUsername(rs.getString("username"));
                acc.setRole(rs.getString("role"));
                acc.setHoten(rs.getString("hoten"));
                acc.setSdt(rs.getString("sdt"));
                acc.setDiachi(rs.getString("diachi"));
                list.add(acc);
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi lấy dữ liệu: " + e.getMessage());
        }
        return list;
    }

    /**
     * Lấy tất cả account bao gồm password
     */
    public List<Account> getAllWithPassword() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM taikhoan ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Account acc = new Account(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("role"),
                    rs.getString("hoten"),
                    rs.getString("sdt"),
                    rs.getString("diachi")
                );
                list.add(acc);
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi lấy dữ liệu có password: " + e.getMessage());
        }
        return list;
    }

    /**
     * Thêm account mới
     */
    public boolean insert(Account acc) {
        String sql = "INSERT INTO taikhoan(username,password,role,hoten,sdt,diachi) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, acc.getUsername());
            pst.setString(2, acc.getPassword());
            pst.setString(3, acc.getRole().toLowerCase());
            pst.setString(4, acc.getHoten());
            pst.setString(5, acc.getSdt());
            pst.setString(6, acc.getDiachi());

            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Lỗi thêm account: " + e.getMessage());
        }
        return false;
    }

    /**
     * Cập nhật account
     */
    public boolean update(Account acc) {
        String sql = "UPDATE taikhoan SET username=?, password=?, role=?, hoten=?, sdt=?, diachi=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, acc.getUsername());
            pst.setString(2, acc.getPassword());
            pst.setString(3, acc.getRole().toLowerCase());
            pst.setString(4, acc.getHoten());
            pst.setString(5, acc.getSdt());
            pst.setString(6, acc.getDiachi());
            pst.setInt(7, acc.getId());

            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Lỗi cập nhật account: " + e.getMessage());
        }
        return false;
    }

    /**
     * Xóa account
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM taikhoan WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            boolean success = pst.executeUpdate() > 0;
            if (success) {
                reorderIDs(); // cập nhật lại ID liên tục sau khi xóa
            }
            return success;
        } catch (SQLException e) {
            System.err.println("❌ Lỗi xóa account: " + e.getMessage());
        }
        return false;
    }

    /**
     * Lấy danh sách account theo role
     */
    public List<Account> getByRole(String role) {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM taikhoan WHERE role = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, role.toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Account acc = new Account(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("hoten"),
                        rs.getString("sdt"),
                        rs.getString("diachi")
                    );
                    list.add(acc);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Cập nhật lại ID liên tục
     * Chỉ dùng nếu bảng không có foreign key liên quan
     */
    public void reorderIDs() {
        String sqlSelect = "SELECT id FROM taikhoan ORDER BY id";
        String sqlUpdate = "UPDATE taikhoan SET id=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sqlSelect)) {

            conn.setAutoCommit(false);
            int newId = 1;
            try (PreparedStatement pst = conn.prepareStatement(sqlUpdate)) {
                while (rs.next()) {
                    int oldId = rs.getInt("id");
                    if (oldId != newId) {
                        pst.setInt(1, newId);
                        pst.setInt(2, oldId);
                        pst.executeUpdate();
                    }
                    newId++;
                }
            }
            conn.commit();
            conn.setAutoCommit(true);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
