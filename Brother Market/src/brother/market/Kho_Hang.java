/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package brother.market;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;



public class Kho_Hang extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Kho_Hang.class.getName());
    private Account account;

    
    private void styleButton(JButton btn, Color bg, Color fg) {
    btn.setFocusPainted(false);
    btn.setContentAreaFilled(true);   // cho phép tô màu nền
    btn.setOpaque(true);              // đảm bảo màu nền hiện rõ
    btn.setBackground(bg);            // màu nền
    btn.setForeground(fg);            // màu chữ
    btn.setBorderPainted(false);      // bỏ viền
}
    public Kho_Hang(Account acc) {
        
        initComponents();
        loadDataKho();
        this.account = acc;
        
                // Hiển thị họ tên
         txt_hoten.setText(acc.getHoten());

         // Hiển thị role trực tiếp từ DB
         txt_role.setText(acc.getRole());


         // Chỉ admin mới thấy nút quản lý nhân viên
         if (!"admin".equalsIgnoreCase(account.getRole())) {
             txt_QuanLyNV.setVisible(false);
         }
         txt_bang.setRowHeight(35);
         txt_bang.setFont(new Font("Arial", Font.PLAIN, 19));
        txt_bang.setRowHeight(22);

        javax.swing.table.JTableHeader header = txt_bang.getTableHeader();
        header.setFont(new Font("Tahoma", Font.BOLD, 16));
        header.setResizingAllowed(false);
        header.setReorderingAllowed(false);
     

        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        styleButton(txt_them, new Color(46, 204, 113), Color.WHITE);    // Nhập: xanh lá
        addHoverEffect(txt_them, new Color(46, 204, 113), new Color(39, 174, 96), Color.WHITE, Color.WHITE);
        styleButton(txt_LamMoi, new Color(241, 196, 15), Color.BLACK); // Làm Mới: vàng sáng, chữ đen dễ nhìn
        addHoverEffect(txt_LamMoi, new Color(241,196,15), new Color(243, 156, 18), Color.BLACK, Color.BLACK);
        styleButton(txt_xoa, new Color(231, 76, 60), Color.WHITE);     // Xóa: đỏ
        addHoverEffect(txt_xoa, new Color(231, 76, 60), new Color(192, 57, 43), Color.WHITE, Color.WHITE);
        
        
        // Hàm để setting cho Thanh Tìm Kiếm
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
    txt_bang.setFont(new Font("Arial", Font.PLAIN, 29));   // Font trong bảng
    txt_bang.setRowHeight(18); // Chiều cao mỗi dòng

    // Header font + lock   
    header.setFont(new Font("Tahoma", Font.BOLD, 16));
    header.setResizingAllowed(false);   // Không cho resize
    header.setReorderingAllowed(false); // Không cho di chuyển cột

        
    }
    private void loadDataKho() {
    String sql = "SELECT id, ma_hang, ten_hang, so_luong FROM kho";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        // Tạo model mới, override isCellEditable
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Mã Hàng", "Tên Hàng", "Số Lượng"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // không cho sửa
            }
        };

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("ma_hang"),
                rs.getString("ten_hang"),
                rs.getInt("so_luong")
            });
        }

        txt_bang.setModel(model);

        // Thiết lập font, màu, hàng cao hơn
        txt_bang.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txt_bang.setRowHeight(25);
        txt_bang.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 16));
        txt_bang.getTableHeader().setBackground(new Color(0, 123, 255));
        txt_bang.getTableHeader().setForeground(Color.WHITE);
        txt_bang.setGridColor(Color.LIGHT_GRAY);
        txt_bang.setSelectionBackground(new Color(255, 193, 7));
        txt_bang.setSelectionForeground(Color.BLACK);

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi load dữ liệu kho:\n" + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}
    private void searchKho(String keyword) {
    DefaultTableModel model = (DefaultTableModel) txt_bang.getModel();
    TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
    txt_bang.setRowSorter(sorter);

    if (keyword.trim().length() == 0) {
        sorter.setRowFilter(null); // reset tìm kiếm
    } else {
        // Tìm kiếm theo Mã Hàng hoặc Tên Hàng
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + keyword, 1, 2));
    }
}
    
 private void addHoverEffect(JButton btn, Color normalBg, Color hoverBg, Color normalFg, Color hoverFg) {
    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btn.setBackground(hoverBg);
            btn.setForeground(hoverFg);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            btn.setBackground(normalBg);
            btn.setForeground(normalFg);
        }
    });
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
        txt_NhapKho = new javax.swing.JButton();
        txt_XuatKho = new javax.swing.JButton();
        txt_NCC = new javax.swing.JButton();
        txt_QuanLyHH = new javax.swing.JButton();
        txt_TrangChu = new javax.swing.JButton();
        txt_KhoChua = new javax.swing.JButton();
        txt_QuanLyNV = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_bang = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        txt_them = new javax.swing.JButton();
        txt_LamMoi = new javax.swing.JButton();
        txt_timkiem = new javax.swing.JTextField();
        txt_xoa = new javax.swing.JButton();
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

        txt_TrangChu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_TrangChu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/house3.png"))); // NOI18N
        txt_TrangChu.setText("Trang Chủ");
        txt_TrangChu.setToolTipText("");
        txt_TrangChu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_TrangChuActionPerformed(evt);
            }
        });

        txt_KhoChua.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_KhoChua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/warehouse.png"))); // NOI18N
        txt_KhoChua.setText("Kho Chứa");
        txt_KhoChua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_KhoChuaActionPerformed(evt);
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
            .addComponent(txt_KhoChua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                .addComponent(txt_KhoChua, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        txt_them.setText("Nhập Hàng");
        txt_them.setToolTipText("");
        txt_them.setBorderPainted(false);
        txt_them.setContentAreaFilled(false);
        txt_them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_themActionPerformed(evt);
            }
        });

        txt_LamMoi.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_LamMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/Loading.png"))); // NOI18N
        txt_LamMoi.setText("Làm Mới");
        txt_LamMoi.setBorderPainted(false);
        txt_LamMoi.setContentAreaFilled(false);
        txt_LamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_LamMoiActionPerformed(evt);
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
        txt_xoa.setText("Xuất Hàng");
        txt_xoa.setBorderPainted(false);
        txt_xoa.setContentAreaFilled(false);
        txt_xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_xoaActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Quản Lý Xuất Kho");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_them)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(236, 236, 236)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 458, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(txt_xoa)
                        .addGap(317, 317, 317)
                        .addComponent(txt_timkiem, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_LamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(86, 86, 86))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_LamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_timkiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_xoa)
                    .addComponent(txt_them))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1214, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 82, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 606, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void txt_NhapKhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NhapKhoActionPerformed
        NhapHang GoForm = new NhapHang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_NhapKhoActionPerformed

    private void txt_XuatKhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_XuatKhoActionPerformed
        Kho_Hang GoForm = new Kho_Hang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_XuatKhoActionPerformed

    private void txt_QuanLyHHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_QuanLyHHActionPerformed
        Quan_Ly_Hang_Hoa GoForm = new Quan_Ly_Hang_Hoa(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_QuanLyHHActionPerformed

    private void txt_timkiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_timkiemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_timkiemActionPerformed

    private void txt_LamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_LamMoiActionPerformed
          txt_timkiem.setText("");
          loadDataKho(); // reload dữ liệu
    }//GEN-LAST:event_txt_LamMoiActionPerformed

    private void txt_themActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_themActionPerformed
        NhapHang GoForm = new  NhapHang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_themActionPerformed

    private void txt_NCCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NCCActionPerformed
        Nha_Cung_Cap GoForm = new Nha_Cung_Cap(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_NCCActionPerformed

    private void txt_TrangChuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_TrangChuActionPerformed
        Trang_Chu GoForm = new Trang_Chu(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_TrangChuActionPerformed

    private void txt_KhoChuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_KhoChuaActionPerformed
        Kho_Hang GoForm = new Kho_Hang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại:
    }//GEN-LAST:event_txt_KhoChuaActionPerformed

    private void txt_QuanLyNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_QuanLyNVActionPerformed
        Quan_Ly_NV GoForm = new Quan_Ly_NV(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_QuanLyNVActionPerformed

    private void txt_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_xoaActionPerformed
        XuatHang GoForm = new XuatHang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_xoaActionPerformed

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
    private javax.swing.JButton txt_KhoChua;
    private javax.swing.JButton txt_LamMoi;
    private javax.swing.JButton txt_NCC;
    private javax.swing.JButton txt_NhapKho;
    private javax.swing.JButton txt_QuanLyHH;
    private javax.swing.JButton txt_QuanLyNV;
    private javax.swing.JButton txt_TrangChu;
    private javax.swing.JButton txt_XuatKho;
    private javax.swing.JTable txt_bang;
    private javax.swing.JLabel txt_hoten;
    private javax.swing.JLabel txt_role;
    private javax.swing.JButton txt_them;
    private javax.swing.JTextField txt_timkiem;
    private javax.swing.JButton txt_xoa;
    // End of variables declaration//GEN-END:variables
}
