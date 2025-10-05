/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package brother.market;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class Tao_PhieuXuat extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Tao_PhieuXuat.class.getName());
    private Account account;

    
    private void styleButton(JButton btn, Color bg, Color fg) {
    btn.setFocusPainted(false);
    btn.setContentAreaFilled(true);   // cho phép tô màu nền
    btn.setOpaque(true);              // đảm bảo màu nền hiện rõ
    btn.setBackground(bg);            // màu nền
    btn.setForeground(fg);            // màu chữ
    btn.setBorderPainted(false);      // bỏ viền
}
   public Tao_PhieuXuat(Account acc) {
    initComponents();
    this.account = acc;

    loadKho(); // load dữ liệu kho
    loadListHH();
    this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);

    // --- Hiển thị thông tin người dùng ---
    txt_hoten.setText(acc.getHoten());
    txt_role.setText(acc.getRole());
    txt_User.setText(acc.getHoten());
    txt_User.setEditable(false);

    // --- Ẩn nút quản lý NV nếu không phải admin ---
    txt_QuanLyNV.setVisible("admin".equalsIgnoreCase(acc.getRole()));

    // --- Hiển thị ngày giờ xuất ---
    Date now = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    txt_NgayXuat.setText(sdf.format(now));
    txt_NgayXuat.setEditable(false);

    // --- Khóa các ô thông tin hàng hóa ---
    txt_MaHH.setEditable(false);
    txt_TenHH.setEditable(false);
    txt_LoaiHH.setEditable(false);

    txt_SoLuong.setEditable(false); // người dùng chưa chọn hàng
    txt_GiaXuat.setEditable(true);  // nhập giá xuất thủ công

    // --- Khi click chọn hàng trong bảng kho ---
    txt_Kho.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int row = txt_Kho.getSelectedRow();
            if (row >= 0) {
                try {
                    String maHH = txt_Kho.getValueAt(row, 0).toString();
                    String tenHH = txt_Kho.getValueAt(row, 1).toString();
                    String loaiHH = txt_Kho.getValueAt(row, 2).toString();
                    String soLuongTon = txt_Kho.getValueAt(row, 3).toString();

                    // --- Fill vào TextField ---
                    txt_MaHH.setText(maHH);
                    txt_TenHH.setText(tenHH);
                    txt_LoaiHH.setText(loaiHH);

                    // --- Cho phép nhập số lượng xuất ---
                    txt_SoLuong.setEditable(true);
                    txt_SoLuong.setText(""); // reset
                    txt_SoLuong.requestFocus();

                    // --- Cho phép nhập giá xuất ---
                    txt_GiaXuat.setEditable(true);
                    txt_GiaXuat.setText(""); // reset

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,
                            "Lỗi khi chọn hàng: " + ex.getMessage(),
                            "Lỗi", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        }
    });
}



    private void loadKho() {
    try {
        // Tạo model mới, không cho người dùng sửa dữ liệu trong JTable
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Đặt tiêu đề cột (4 cột vì không có đơn giá)
        model.setColumnIdentifiers(new Object[]{
            "Mã hàng", "Tên hàng", "Loại hàng", "Số lượng tồn"
        });

        // Gán model cho bảng txt_Kho
        txt_Kho.setModel(model);

        // Kết nối CSDL
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_hang, ten_hang, loai_hang, so_luong FROM kho";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        // Đổ dữ liệu vào bảng
        while (rs.next()) {
            String maHang = rs.getString("ma_hang");
            String tenHang = rs.getString("ten_hang");
            String loaiHang = rs.getString("loai_hang");
            int soLuong = rs.getInt("so_luong");

            // Thêm vào bảng
            model.addRow(new Object[]{
                maHang, tenHang, loaiHang, soLuong
            });
        }

        // Căn chỉnh độ rộng cột
        txt_Kho.getColumnModel().getColumn(0).setPreferredWidth(100); // Mã hàng
        txt_Kho.getColumnModel().getColumn(1).setPreferredWidth(200); // Tên hàng
        txt_Kho.getColumnModel().getColumn(2).setPreferredWidth(150); // Loại hàng
        txt_Kho.getColumnModel().getColumn(3).setPreferredWidth(120); // Số lượng tồn

        // Khóa header không cho kéo/resize
        txt_Kho.getTableHeader().setReorderingAllowed(false);
        txt_Kho.getTableHeader().setResizingAllowed(false);

        // Đóng kết nối
        rs.close();
        stmt.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, 
            "Lỗi tải dữ liệu kho: " + e.getMessage(),
            "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
}
    private void loadListHH() {
    // Tạo model mới và khóa chỉnh sửa
    DefaultTableModel model = new DefaultTableModel(
        new Object[][]{}, // dữ liệu trống ban đầu
        new String[]{"Mã hàng", "Tên hàng", "Loại hàng", "Số lượng", "Đơn giá", "Thành tiền"} // tiêu đề cột
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // không cho sửa ô
        }
    };

    // Gắn model vào JTable
    txt_ListHH.setModel(model);
}



   
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txt_hoten = new javax.swing.JLabel();
        txt_role = new javax.swing.JLabel();
        txt_NhapH = new javax.swing.JButton();
        txt_XuatHang = new javax.swing.JButton();
        txt_NCC = new javax.swing.JButton();
        txt_QuanLyHH = new javax.swing.JButton();
        txt_QuanLyNV = new javax.swing.JButton();
        txt_TrangChu = new javax.swing.JButton();
        txt_LichSu1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_Kho = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_Them = new javax.swing.JButton();
        txt_xoa = new javax.swing.JButton();
        txt_Sua = new javax.swing.JButton();
        txt_SoLuong = new javax.swing.JTextField();
        txt_LoaiHH = new javax.swing.JTextField();
        txt_l = new javax.swing.JLabel();
        txt_MaHH = new javax.swing.JTextField();
        txt_TenHH = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txt_GiaXuat = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_ListHH = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        txt_IDPhieu = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txt_User = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txt_KhachHang = new javax.swing.JTextField();
        txt_SDT = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txt_DiaChi = new javax.swing.JTextField();
        jadjd = new javax.swing.JLabel();
        txt_NhapHang = new javax.swing.JButton();
        txt_TongTien = new javax.swing.JLabel();
        txt_NgayXuat = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txt_TongTien1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setForeground(new java.awt.Color(204, 204, 204));

        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/profile.png"))); // NOI18N

        txt_hoten.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_hoten.setText("Nguyen Dinh Manh");

        txt_role.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        txt_role.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txt_role.setText("Quản Lý");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_hoten, javax.swing.GroupLayout.DEFAULT_SIZE, 223, Short.MAX_VALUE)
                    .addComponent(txt_role, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txt_hoten)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_role)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        txt_NhapH.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NhapH.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/input.png"))); // NOI18N
        txt_NhapH.setText("Nhập Hàng");
        txt_NhapH.setToolTipText("");
        txt_NhapH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NhapHActionPerformed(evt);
            }
        });

        txt_XuatHang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_XuatHang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/output.png"))); // NOI18N
        txt_XuatHang.setText("Xuất Hàng");
        txt_XuatHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_XuatHangActionPerformed(evt);
            }
        });

        txt_NCC.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NCC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/company.png"))); // NOI18N
        txt_NCC.setText("Nhà Cung Cấp");
        txt_NCC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NCCActionPerformed(evt);
            }
        });

        txt_QuanLyHH.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_QuanLyHH.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/open.png"))); // NOI18N
        txt_QuanLyHH.setText("Quản Lý Hàng Hóa");
        txt_QuanLyHH.setBorderPainted(false);
        txt_QuanLyHH.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txt_QuanLyHH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_QuanLyHHActionPerformed(evt);
            }
        });

        txt_QuanLyNV.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_QuanLyNV.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/company.png"))); // NOI18N
        txt_QuanLyNV.setText("Quản Lý Nhân Viên");
        txt_QuanLyNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_QuanLyNVActionPerformed(evt);
            }
        });

        txt_TrangChu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_TrangChu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/house3.png"))); // NOI18N
        txt_TrangChu.setText("Trang Chủ");
        txt_TrangChu.setToolTipText("");
        txt_TrangChu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_TrangChuActionPerformed(evt);
            }
        });

        txt_LichSu1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_LichSu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/warehouse.png"))); // NOI18N
        txt_LichSu1.setText("Kho Chứa");
        txt_LichSu1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_LichSu1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_NhapH, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_XuatHang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_QuanLyHH, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_NCC, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_QuanLyNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_TrangChu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_LichSu1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_TrangChu, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NhapH, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_XuatHang, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_LichSu1, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_QuanLyHH, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NCC, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_QuanLyNV, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        txt_Kho.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(txt_Kho);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Nhập Thông Tin");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Mã Hàng Hóa");

        txt_Them.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_Them.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/add (1).png"))); // NOI18N
        txt_Them.setText("Thêm");
        txt_Them.setBorderPainted(false);
        txt_Them.setContentAreaFilled(false);
        txt_Them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ThemActionPerformed(evt);
            }
        });

        txt_xoa.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_xoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/minus (1).png"))); // NOI18N
        txt_xoa.setText("Xóa");
        txt_xoa.setBorderPainted(false);
        txt_xoa.setContentAreaFilled(false);
        txt_xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_xoaActionPerformed(evt);
            }
        });

        txt_Sua.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_Sua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/pencil.png"))); // NOI18N
        txt_Sua.setText("Sửa");
        txt_Sua.setBorderPainted(false);
        txt_Sua.setContentAreaFilled(false);
        txt_Sua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_SuaActionPerformed(evt);
            }
        });

        txt_SoLuong.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_SoLuong.setToolTipText("");
        txt_SoLuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_SoLuongActionPerformed(evt);
            }
        });

        txt_LoaiHH.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_LoaiHH.setToolTipText("");
        txt_LoaiHH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_LoaiHHActionPerformed(evt);
            }
        });

        txt_l.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_l.setText("Loại Hàng Hóa");

        txt_MaHH.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_MaHH.setToolTipText("");
        txt_MaHH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_MaHHActionPerformed(evt);
            }
        });

        txt_TenHH.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_TenHH.setToolTipText("");
        txt_TenHH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_TenHHActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Tên Hàng Hóa");

        txt_GiaXuat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_GiaXuat.setToolTipText("");
        txt_GiaXuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_GiaXuatActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Giá Xuất");
        jLabel7.setToolTipText("");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setText("Số lượng ");
        jLabel8.setToolTipText("");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txt_MaHH)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(txt_LoaiHH, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txt_l, javax.swing.GroupLayout.Alignment.LEADING)))
                                    .addComponent(txt_SoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(46, 46, 46)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_TenHH)
                                    .addComponent(txt_GiaXuat)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel7)
                                            .addComponent(jLabel5))
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(txt_Them)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txt_xoa)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_Sua, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_MaHH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_TenHH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(txt_l, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_LoaiHH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_GiaXuat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_SoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(86, 86, 86)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_xoa)
                    .addComponent(txt_Sua)
                    .addComponent(txt_Them))
                .addGap(26, 26, 26))
        );

        txt_ListHH.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(txt_ListHH);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 464, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setText("Phiếu Xuất");

        txt_IDPhieu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_IDPhieu.setToolTipText("");
        txt_IDPhieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_IDPhieuActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setText("Người Xuất");

        txt_User.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_User.setToolTipText("");
        txt_User.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_UserActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setText("Khách Hàng");

        txt_KhachHang.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_KhachHang.setToolTipText("");
        txt_KhachHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_KhachHangActionPerformed(evt);
            }
        });

        txt_SDT.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_SDT.setToolTipText("");
        txt_SDT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_SDTActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setText("Số Điện Thoại");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel14.setText("Địa Chỉ");

        txt_DiaChi.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_DiaChi.setToolTipText("");
        txt_DiaChi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_DiaChiActionPerformed(evt);
            }
        });

        jadjd.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jadjd.setForeground(new java.awt.Color(255, 51, 51));
        jadjd.setText("Tổng");

        txt_NhapHang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NhapHang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/check.png"))); // NOI18N
        txt_NhapHang.setText("Xuất Hàng");
        txt_NhapHang.setBorderPainted(false);
        txt_NhapHang.setContentAreaFilled(false);
        txt_NhapHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NhapHangActionPerformed(evt);
            }
        });

        txt_TongTien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_TongTien.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        txt_NgayXuat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_NgayXuat.setToolTipText("");
        txt_NgayXuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NgayXuatActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel15.setText("Ngày Xuất");

        txt_TongTien1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_TongTien1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txt_NhapHang, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(80, 80, 80)
                                        .addComponent(txt_TongTien, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 17, Short.MAX_VALUE))
                            .addComponent(txt_IDPhieu)
                            .addComponent(txt_User)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt_KhachHang, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_SDT, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_DiaChi, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_NgayXuat, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jadjd, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_TongTien1, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_IDPhieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_User, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_KhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_SDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_DiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NgayXuat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jadjd, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_TongTien1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NhapHang)
                .addGap(43, 43, 43)
                .addComponent(txt_TongTien, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(77, 77, 77))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(56, 56, 56))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_NhapHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NhapHActionPerformed
        NhapHang GoForm = new NhapHang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_NhapHActionPerformed

    private void txt_XuatHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_XuatHangActionPerformed
        XuatHang GoForm = new XuatHang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_XuatHangActionPerformed

    private void txt_NCCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NCCActionPerformed
        Nha_Cung_Cap GoForm = new Nha_Cung_Cap(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_NCCActionPerformed

    private void txt_QuanLyHHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_QuanLyHHActionPerformed
        Quan_Ly_Hang_Hoa GoForm = new Quan_Ly_Hang_Hoa(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_QuanLyHHActionPerformed

    private void txt_GiaXuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_GiaXuatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_GiaXuatActionPerformed

    private void txt_LoaiHHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_LoaiHHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_LoaiHHActionPerformed

    private void txt_TenHHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_TenHHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_TenHHActionPerformed

    private void txt_MaHHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_MaHHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_MaHHActionPerformed

    private void txt_SoLuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SoLuongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SoLuongActionPerformed

    private void txt_SuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SuaActionPerformed
        DefaultTableModel model = (DefaultTableModel) txt_ListHH.getModel();
int selectedRow = txt_ListHH.getSelectedRow();

if (selectedRow >= 0) {
    try {
        // --- 1. Lấy số lượng hiện tại ---
        String currentQtyStr = model.getValueAt(selectedRow, 3).toString();
        String input = JOptionPane.showInputDialog(this, 
                "Nhập số lượng xuất mới:", currentQtyStr);

        if (input == null || input.trim().isEmpty()) return; // người dùng bấm Cancel

        double soLuongMoi = Double.parseDouble(input);
        if (soLuongMoi <= 0) {
            JOptionPane.showMessageDialog(this, "⚠️ Số lượng phải lớn hơn 0!");
            return;
        }

        // --- 2. Lấy đơn giá hiện tại ---
        String donGiaStr = model.getValueAt(selectedRow, 4).toString()
                .replace(".", "")
                .replace(",", "")
                .replace("đ", "")
                .trim();

        double donGia = Double.parseDouble(donGiaStr);

        // --- 3. Tính lại thành tiền ---
        double thanhTien = soLuongMoi * donGia;

        // --- 4. Cập nhật lại bảng ---
        NumberFormat currencyVN = NumberFormat.getInstance(new Locale("vi", "VN"));
        model.setValueAt(soLuongMoi, selectedRow, 3);                          // cột Số lượng
        model.setValueAt(currencyVN.format(donGia) + " đ", selectedRow, 4);    // cột Đơn giá
        model.setValueAt(currencyVN.format(thanhTien) + " đ", selectedRow, 5); // cột Thành tiền

        // --- 5. Cập nhật tổng tiền toàn bảng ---
        double tongTien = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            Object oThanhTien = model.getValueAt(i, 5);
            if (oThanhTien == null) continue;

            String valStr = oThanhTien.toString()
                    .replace(".", "")
                    .replace(",", "")
                    .replace("đ", "")
                    .trim();

            if (!valStr.isEmpty()) {
                try {
                    tongTien += Double.parseDouble(valStr);
                } catch (NumberFormatException e) {
                    System.err.println("Lỗi khi đọc thành tiền ở dòng " + i + ": " + valStr);
                }
            }
        }

        // --- 6. Hiển thị tổng tiền mới ---
        txt_TongTien.setText(currencyVN.format(tongTien) + " đ");

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "❌ Số lượng không hợp lệ!");
    }
} else {
    JOptionPane.showMessageDialog(this, "⚠️ Vui lòng chọn dòng cần sửa!");
}

    }//GEN-LAST:event_txt_SuaActionPerformed

    private void txt_ThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ThemActionPerformed
       DefaultTableModel model = (DefaultTableModel) txt_ListHH.getModel();

try {
    String maHang = txt_MaHH.getText().trim();
    String tenHang = txt_TenHH.getText().trim();
    String loaiHang = txt_LoaiHH.getText().trim();
    int soLuongMoi = Integer.parseInt(txt_SoLuong.getText().trim());
    double donGia = Double.parseDouble(txt_GiaXuat.getText().trim());

    if (soLuongMoi <= 0 || donGia <= 0) {
        JOptionPane.showMessageDialog(this, "Số lượng và đơn giá phải lớn hơn 0!");
        return;
    }

    int rowKho = txt_Kho.getSelectedRow();
    int soLuongTon = Integer.parseInt(txt_Kho.getValueAt(rowKho, 3).toString());
    if (soLuongMoi > soLuongTon) {
        JOptionPane.showMessageDialog(this, "❌ Số lượng xuất vượt quá tồn kho!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    boolean daTonTai = false;
    for (int i = 0; i < model.getRowCount(); i++) {
        if (maHang.equalsIgnoreCase(model.getValueAt(i, 0).toString())) {
            int soLuongCu = Integer.parseInt(model.getValueAt(i, 3).toString());
            int soLuongMoiTong = soLuongCu + soLuongMoi;
            if (soLuongMoiTong > soLuongTon) {
                JOptionPane.showMessageDialog(this, "❌ Tổng số lượng xuất vượt quá tồn kho!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            double thanhTienMoi = soLuongMoiTong * donGia;
            model.setValueAt(soLuongMoiTong, i, 3);
            model.setValueAt(donGia, i, 4);        // lưu giá xuất dạng số
            model.setValueAt(thanhTienMoi, i, 5);  // lưu thành tiền dạng số
            daTonTai = true;
            break;
        }
    }

    if (!daTonTai) {
        model.addRow(new Object[]{maHang, tenHang, loaiHang, soLuongMoi, donGia, soLuongMoi * donGia});
    }

    // ==== CẬP NHẬT TỔNG TIỀN ====
    double tongTien = 0;
    for (int i = 0; i < model.getRowCount(); i++) {
        tongTien += Double.parseDouble(model.getValueAt(i, 5).toString());
    }
    txt_TongTien1.setText(NumberFormat.getCurrencyInstance(new Locale("vi", "VN")).format(tongTien));

    // ==== CẬP NHẬT SỐ LƯỢNG TỒN KHO ====
    txt_Kho.setValueAt(soLuongTon - soLuongMoi, rowKho, 3);

    // ==== RESET INPUT ====
    txt_MaHH.setText("");
    txt_TenHH.setText("");
    txt_LoaiHH.setText("");
    txt_SoLuong.setText("");
    txt_GiaXuat.setText("");
    txt_MaHH.requestFocus();

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Sai định dạng số ở Số lượng hoặc Đơn giá!");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Lỗi khi thêm hàng hóa: " + e.getMessage());
    e.printStackTrace();
}

    }//GEN-LAST:event_txt_ThemActionPerformed

    private void txt_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_xoaActionPerformed
        try {
    DefaultTableModel model = (DefaultTableModel) txt_ListHH.getModel();
    int selectedRow = txt_ListHH.getSelectedRow();

    if (selectedRow >= 0) {
        // --- 1. Xóa dòng được chọn ---
        model.removeRow(selectedRow);

        // --- 2. Cập nhật lại tổng tiền ---
        double tongTien = 0;
        NumberFormat currencyVN = NumberFormat.getInstance(new Locale("vi", "VN"));

        for (int i = 0; i < model.getRowCount(); i++) {
            Object oThanhTien = model.getValueAt(i, 5); // cột 5 = thành tiền
            if (oThanhTien == null) continue;

            String valStr = oThanhTien.toString()
                    .replace(".", "")
                    .replace(",", "")
                    .replace("đ", "")
                    .trim();

            if (!valStr.isEmpty()) {
                try {
                    tongTien += Double.parseDouble(valStr);
                } catch (NumberFormatException e) {
                    System.err.println("Lỗi chuyển số ở dòng " + i + ": " + valStr);
                }
            }
        }

        // --- 3. Hiển thị tổng tiền mới ---
        txt_TongTien.setText(currencyVN.format(tongTien) + " đ");

    } else {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa!");
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Lỗi khi xóa hàng: " + e.getMessage());
    e.printStackTrace();
}
    }//GEN-LAST:event_txt_xoaActionPerformed

    private void txt_QuanLyNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_QuanLyNVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_QuanLyNVActionPerformed

    private void txt_IDPhieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_IDPhieuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_IDPhieuActionPerformed

    private void txt_UserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_UserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_UserActionPerformed

    private void txt_TrangChuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_TrangChuActionPerformed
        Trang_Chu GoForm = new Trang_Chu(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_TrangChuActionPerformed

    private void txt_LichSu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_LichSu1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_LichSu1ActionPerformed

    private void txt_KhachHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_KhachHangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_KhachHangActionPerformed

    private void txt_SDTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SDTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SDTActionPerformed

    private void txt_DiaChiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_DiaChiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_DiaChiActionPerformed

    private void txt_NhapHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NhapHangActionPerformed
        try {
    // --- 1️⃣ Lấy dữ liệu từ form ---
    String maPhieu = txt_IDPhieu.getText().trim();
    String nguoiXuat = txt_User.getText().trim();
    String khachHang = txt_KhachHang.getText().trim();
    String sdt = txt_SDT.getText().trim();
    String diaChi = txt_DiaChi.getText().trim();

    if (maPhieu.isEmpty() || nguoiXuat.isEmpty() || khachHang.isEmpty()) {
        JOptionPane.showMessageDialog(this, "⚠️ Vui lòng nhập đầy đủ thông tin phiếu xuất!");
        return;
    }

    // --- 2️⃣ Lấy dữ liệu từ JTable ---
    DefaultTableModel model = (DefaultTableModel) txt_ListHH.getModel();
    if (model.getRowCount() == 0) {
        JOptionPane.showMessageDialog(this, "❌ Chưa có hàng hóa trong phiếu xuất!");
        return;
    }

    // --- 3️⃣ Tạo DAO và kiểm tra mã phiếu ---
    PhieuXuatDao dao = new PhieuXuatDao();

    if (dao.maPhieuDaTonTai(maPhieu)) {
        JOptionPane.showMessageDialog(this, "❌ Mã phiếu xuất đã tồn tại!");
        return;
    }

    // --- 4️⃣ Thực hiện lưu phiếu xuất (DAO tự tính tổng tiền & cập nhật kho) ---
    boolean success = dao.themPhieuXuatFull(maPhieu, nguoiXuat, khachHang, sdt, diaChi, model);

    if (success) {
        // --- 5️⃣ Tính tổng tiền hiển thị ---
        double tongTien = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            Object donGiaObj = model.getValueAt(i, 2);
            Object soLuongObj = model.getValueAt(i, 3);

            double donGia = 0;
            int soLuong = 0;

            try {
                donGia = (donGiaObj != null && !donGiaObj.toString().isEmpty())
                        ? Double.parseDouble(donGiaObj.toString().replaceAll("[^0-9.]", ""))
                        : 0;
                soLuong = (soLuongObj != null && !soLuongObj.toString().isEmpty())
                        ? Integer.parseInt(soLuongObj.toString().replaceAll("[^0-9]", ""))
                        : 0;
            } catch (Exception ex) {
                // bỏ qua lỗi định dạng từng dòng
            }

            tongTien += donGia * soLuong;
        }

        // --- 6️⃣ Hiển thị tổng tiền đã định dạng ---
        txt_TongTien.setText(dao.dinhDangTien(tongTien));

        JOptionPane.showMessageDialog(this,
                "✅ Xuất hàng thành công!\nTổng tiền: " + dao.dinhDangTien(tongTien));

        // --- 7️⃣ Xóa bảng và reset form ---
        model.setRowCount(0);
        txt_TongTien.setText("");

    } else {
        JOptionPane.showMessageDialog(this, "Lỗi khi lưu phiếu xuất!");
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Lỗi khi lưu phiếu xuất: " + e.getMessage());
    e.printStackTrace();
}



    }//GEN-LAST:event_txt_NhapHangActionPerformed

    private void txt_NgayXuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NgayXuatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_NgayXuatActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
        // new Nha_Cung_Cap().setVisible(true); // bỏ dòng này
        // Chỉ chạy Login
        new Login().setVisible(true);
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel jadjd;
    private javax.swing.JTextField txt_DiaChi;
    private javax.swing.JTextField txt_GiaXuat;
    private javax.swing.JTextField txt_IDPhieu;
    private javax.swing.JTextField txt_KhachHang;
    private javax.swing.JTable txt_Kho;
    private javax.swing.JButton txt_LichSu1;
    private javax.swing.JTable txt_ListHH;
    private javax.swing.JTextField txt_LoaiHH;
    private javax.swing.JTextField txt_MaHH;
    private javax.swing.JButton txt_NCC;
    private javax.swing.JTextField txt_NgayXuat;
    private javax.swing.JButton txt_NhapH;
    private javax.swing.JButton txt_NhapHang;
    private javax.swing.JButton txt_QuanLyHH;
    private javax.swing.JButton txt_QuanLyNV;
    private javax.swing.JTextField txt_SDT;
    private javax.swing.JTextField txt_SoLuong;
    private javax.swing.JButton txt_Sua;
    private javax.swing.JTextField txt_TenHH;
    private javax.swing.JButton txt_Them;
    private javax.swing.JLabel txt_TongTien;
    private javax.swing.JLabel txt_TongTien1;
    private javax.swing.JButton txt_TrangChu;
    private javax.swing.JTextField txt_User;
    private javax.swing.JButton txt_XuatHang;
    private javax.swing.JLabel txt_hoten;
    private javax.swing.JLabel txt_l;
    private javax.swing.JLabel txt_role;
    private javax.swing.JButton txt_xoa;
    // End of variables declaration//GEN-END:variables
}
