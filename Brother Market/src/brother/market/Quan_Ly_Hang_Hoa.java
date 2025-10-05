package brother.market;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
//thu vien de quy dinh gia VND
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
 
public class Quan_Ly_Hang_Hoa extends javax.swing.JFrame {
    
    
   private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(Quan_Ly_Hang_Hoa.class.getName());
   private Account account;

    public Quan_Ly_Hang_Hoa(Account acc) {
        initComponents();
        loadHangHoaTable();
        this.account = acc;
        
           // Hiển thị họ tên
        txt_hoten.setText(acc.getHoten());

        // Hiển thị role trực tiếp từ DB
        txt_role.setText(acc.getRole());


    // Chỉ admin mới thấy nút quản lý nhân viên
    if (!"admin".equalsIgnoreCase(account.getRole())) {
        txt_QuanLyNV.setVisible(false);
    }
        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);

        styleButton(txt_them, new Color(52, 152, 219), Color.WHITE);
        styleButton(txt_sua, new Color(230, 126, 34), Color.WHITE);
        styleButton(txt_xoa, new Color(231, 76, 60), Color.WHITE);
        styleButton(txt_lammoi, new Color(127, 140, 141), Color.WHITE); 

        // Thanh tìm kiếm
        txt_timkiem.setText("Nhập Nội Dung Tìm Kiếm.....");
        txt_timkiem.setForeground(Color.GRAY);
        txt_timkiem.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (txt_timkiem.getText().equals("Nhập Nội Dung Tìm Kiếm.....")) {
                    txt_timkiem.setText("");
                    txt_timkiem.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (txt_timkiem.getText().isEmpty()) {
                    txt_timkiem.setText("Nhập Nội Dung Tìm Kiếm.....");
                    txt_timkiem.setForeground(Color.GRAY);
                }
            }
        });

        // Custom JTable
        txt_bang.setFont(new Font("Arial", Font.PLAIN, 19));
        txt_bang.setRowHeight(22);

        javax.swing.table.JTableHeader header = txt_bang.getTableHeader();
        header.setFont(new Font("Tahoma", Font.BOLD, 16));
        header.setResizingAllowed(false);
        header.setReorderingAllowed(false);
    }

    private void styleButton(JButton btn, Color bg, Color fg) {
    btn.setFocusPainted(false);
    btn.setContentAreaFilled(true);
    btn.setOpaque(true);
    btn.setBackground(bg);
    btn.setForeground(fg);
    btn.setBorderPainted(false);

    // Lưu màu gốc
    Color originalBg = bg;
    Color hoverBg = bg.darker(); // Màu khi hover (tối hơn)

    // Thêm hiệu ứng hover
    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btn.setBackground(hoverBg);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            btn.setBackground(originalBg);
        }
    });
    }
    private String formatCurrency(double value) {
    DecimalFormatSymbols symbols = new DecimalFormatSymbols();
    symbols.setGroupingSeparator('.'); // dùng dấu . ngăn cách nghìn
    symbols.setDecimalSeparator(','); // dùng , cho phần thập phân (nếu có)

    DecimalFormat df = new DecimalFormat("#,###", symbols);
    return df.format(value) + " đ"; // Thêm ký tự " đ" vào sau số
}
    

    public void loadHangHoaTable() {
    String[] columnNames = {"Mã HH", "Tên HH", "Loại", "Đơn giá"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String sql = "SELECT ma_hang, ten_hang, loai_hang, don_gia FROM hang_hoa";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = {
                    rs.getString("ma_hang"),
                    rs.getString("ten_hang"),
                    rs.getString("loai_hang"),
                    formatCurrency(rs.getDouble("don_gia"))
                };
                model.addRow(row);
            }

            txt_bang.setModel(model);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        txt_bang.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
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
        txt_TrangChu = new javax.swing.JButton();
        txt_NhapKho = new javax.swing.JButton();
        txt_XuatKho = new javax.swing.JButton();
        txt_LichSu1 = new javax.swing.JButton();
        txt_NCC = new javax.swing.JButton();
        txt_QuanLyHH = new javax.swing.JButton();
        txt_QuanLyNV = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_bang = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        txt_them = new javax.swing.JButton();
        txt_lammoi = new javax.swing.JButton();
        txt_timkiem = new javax.swing.JTextField();
        txt_xoa = new javax.swing.JButton();
        txt_sua = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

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
                    .addComponent(txt_hoten, javax.swing.GroupLayout.DEFAULT_SIZE, 222, Short.MAX_VALUE)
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

        txt_TrangChu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_TrangChu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/house3.png"))); // NOI18N
        txt_TrangChu.setText("Trang Chủ");
        txt_TrangChu.setToolTipText("");
        txt_TrangChu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_TrangChuActionPerformed(evt);
            }
        });

        txt_NhapKho.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NhapKho.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/input.png"))); // NOI18N
        txt_NhapKho.setText("Nhập Hàng");
        txt_NhapKho.setToolTipText("");
        txt_NhapKho.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NhapKhoActionPerformed(evt);
            }
        });

        txt_XuatKho.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_XuatKho.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/output.png"))); // NOI18N
        txt_XuatKho.setText("Xuất Hàng");
        txt_XuatKho.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_XuatKhoActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_NhapKho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_NCC, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_TrangChu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_XuatKho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_QuanLyHH, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_LichSu1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_QuanLyNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_TrangChu, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NhapKho, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_XuatKho, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        txt_bang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_bang.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(txt_bang);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        txt_them.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_them.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/add (1).png"))); // NOI18N
        txt_them.setText("Thêm");
        txt_them.setBorderPainted(false);
        txt_them.setContentAreaFilled(false);
        txt_them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_themActionPerformed(evt);
            }
        });

        txt_lammoi.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_lammoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/Loading.png"))); // NOI18N
        txt_lammoi.setText("Làm Mới");
        txt_lammoi.setBorderPainted(false);
        txt_lammoi.setContentAreaFilled(false);
        txt_lammoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_lammoiActionPerformed(evt);
            }
        });

        txt_timkiem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_timkiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_timkiemActionPerformed(evt);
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

        txt_sua.setBackground(new java.awt.Color(0, 51, 255));
        txt_sua.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_sua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/pencil.png"))); // NOI18N
        txt_sua.setText("Sửa");
        txt_sua.setBorderPainted(false);
        txt_sua.setContentAreaFilled(false);
        txt_sua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_suaActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Quản Lý Hàng Hóa");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(txt_them)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_sua)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_xoa)
                .addGap(235, 235, 235)
                .addComponent(txt_timkiem, javax.swing.GroupLayout.DEFAULT_SIZE, 262, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_lammoi, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(433, 433, 433)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt_them)
                        .addComponent(txt_sua)
                        .addComponent(txt_xoa))
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt_lammoi, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txt_timkiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 30, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 631, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(76, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_timkiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_timkiemActionPerformed
         String keyword = txt_timkiem.getText().trim(); // Lấy từ textfield và loại bỏ khoảng trắng

    if (keyword.isEmpty() || keyword.equals("Nhập Nội Dung Tìm Kiếm.....")) {
        loadHangHoaTable(); // Nếu trống, load lại toàn bộ bảng
        return;
    }

    String[] columnNames = {"Mã HH", "Tên HH", "Loại", "Đơn giá"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    // Truy vấn tìm kiếm theo nhiều cột: mã, tên, loại, giá
    String sql = "SELECT ma_hang, ten_hang, loai_hang, don_gia FROM hang_hoa "
               + "WHERE ma_hang LIKE '%" + keyword + "%' "
               + "OR ten_hang LIKE '%" + keyword + "%' "
               + "OR loai_hang LIKE '%" + keyword + "%' "
               + "OR don_gia LIKE '%" + keyword + "%'";

    try (Connection conn = DatabaseConnection.getConnection();
     Statement stmt = conn.createStatement();
     ResultSet rs = stmt.executeQuery(sql)) {

    // Tạo model tạm để chứa kết quả tìm
    DefaultTableModel searchModel = new DefaultTableModel(
        new Object[]{"Mã Hàng", "Tên Hàng", "Loại Hàng", "Đơn Giá"}, 0
    );

    while (rs.next()) {
        Object[] row = {
            rs.getString("ma_hang"),
            rs.getString("ten_hang"),
            rs.getString("loai_hang"),
            formatCurrency(rs.getDouble("don_gia"))
        };
        searchModel.addRow(row);
    }

    if (searchModel.getRowCount() > 0) {
        // Nếu có kết quả thì mới gán vào bảng
        txt_bang.setModel(searchModel);
    } else {
        // Không có kết quả -> giữ nguyên bảng cũ và báo
        JOptionPane.showMessageDialog(this,
            "Không tìm thấy kết quả phù hợp!",
            "Thông báo",
            JOptionPane.INFORMATION_MESSAGE);
    }

} catch (SQLException ex) {
    ex.printStackTrace();
}
    }//GEN-LAST:event_txt_timkiemActionPerformed

    private void txt_lammoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_lammoiActionPerformed
        loadHangHoaTable();
    }//GEN-LAST:event_txt_lammoiActionPerformed

    private void txt_themActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_themActionPerformed
        Them_QLHH form = new Them_QLHH(this);
        form.setLocationRelativeTo(this);
        form.setVisible(true);
    }//GEN-LAST:event_txt_themActionPerformed
    public Object[] getSelectedHangHoa() {
    int selectedRow = txt_bang.getSelectedRow();
    if (selectedRow == -1) return null;

    Object[] hangHoa = new Object[4]; // chỉ 4 cột
    for (int i = 0; i < 4; i++) {
        hangHoa[i] = txt_bang.getValueAt(selectedRow, i);
    }
    return hangHoa;
}

    private void txt_suaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_suaActionPerformed
    int selectedRow = txt_bang.getSelectedRow();
if (selectedRow == -1) {
    JOptionPane.showMessageDialog(this, "Vui lòng chọn một hàng để sửa!");
    return;
}

// Lấy dữ liệu hàng đang chọn
Object[] hangHoa = new Object[4]; // 4 cột: ma_hang, ten_hang, loai, don_gia
for (int i = 0; i < 4; i++) {
    hangHoa[i] = txt_bang.getValueAt(selectedRow, i);
}


// Mở form sửa
Sua_QLHH formSua = new Sua_QLHH(hangHoa, this);
formSua.setLocationRelativeTo(this);
formSua.setVisible(true);
    }//GEN-LAST:event_txt_suaActionPerformed

    private void txt_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_xoaActionPerformed
       int selectedRow = txt_bang.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một hàng để xóa!");
        return;
    }

    // Lấy mã hàng hóa (giả sử cột đầu tiên là ma_hh)
    String maHang = txt_bang.getValueAt(selectedRow, 0).toString();

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa hàng hóa có mã: " + maHang + " ?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {
        HangHoaDao dao = new HangHoaDao();
        boolean success = dao.xoaHangHoa(maHang);

        if (success) {
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadHangHoaTable(); // load lại bảng sau khi xóa
        } else {
            JOptionPane.showMessageDialog(this, "Xóa thất bại!");
        }
    }
    }//GEN-LAST:event_txt_xoaActionPerformed

    private void txt_TrangChuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_TrangChuActionPerformed
        Trang_Chu GoForm = new Trang_Chu(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_TrangChuActionPerformed

    private void txt_NhapKhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NhapKhoActionPerformed
        NhapHang GoForm = new NhapHang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_NhapKhoActionPerformed

    private void txt_XuatKhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_XuatKhoActionPerformed
        XuatHang GoForm = new XuatHang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_XuatKhoActionPerformed

    private void txt_LichSu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_LichSu1ActionPerformed
        Kho_Hang GoForm = new Kho_Hang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_LichSu1ActionPerformed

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

    private void txt_QuanLyNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_QuanLyNVActionPerformed
        Quan_Ly_NV GoForm = new Quan_Ly_NV(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_QuanLyNVActionPerformed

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
    new Login().setVisible(true);
});

         }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton txt_LichSu1;
    private javax.swing.JButton txt_NCC;
    private javax.swing.JButton txt_NhapKho;
    private javax.swing.JButton txt_QuanLyHH;
    private javax.swing.JButton txt_QuanLyNV;
    private javax.swing.JButton txt_TrangChu;
    private javax.swing.JButton txt_XuatKho;
    private javax.swing.JTable txt_bang;
    private javax.swing.JLabel txt_hoten;
    private javax.swing.JButton txt_lammoi;
    private javax.swing.JLabel txt_role;
    private javax.swing.JButton txt_sua;
    private javax.swing.JButton txt_them;
    private javax.swing.JTextField txt_timkiem;
    private javax.swing.JButton txt_xoa;
    // End of variables declaration//GEN-END:variables
}
