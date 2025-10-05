/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package brother.market;

import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

// iText
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;
import java.sql.Timestamp;





public class NhapHang extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(NhapHang.class.getName());
    private Account account;

    
    private void styleButton(JButton btn, Color bg, Color fg) {
    btn.setFocusPainted(false);
    btn.setContentAreaFilled(true);   // cho phép tô màu nền
    btn.setOpaque(true);              // đảm bảo màu nền hiện rõ
    btn.setBackground(bg);            // màu nền
    btn.setForeground(fg);            // màu chữ
    btn.setBorderPainted(false);      // bỏ viền
}
    public NhapHang(Account acc) {
        initComponents();
        loadPhieuNhap();
        this.account = acc;
        
           // Hiển thị họ tên
        txt_hoten.setText(acc.getHoten());

        // Hiển thị role trực tiếp từ DB
        txt_role.setText(acc.getRole());


    // Chỉ admin mới thấy nút quản lý nhân viên
    if (!"admin".equalsIgnoreCase(account.getRole())) {
        txt_QuanLyNV.setVisible(false);
    }
    
        txt_bang.setDefaultEditor(Object.class, null);

        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        styleButton(txt_tao, new Color(46, 204, 113), Color.WHITE);    // Nhập: xanh lá
        addHoverEffect(txt_tao, new Color(46, 204, 113), new Color(39, 174, 96), Color.WHITE, Color.WHITE);
        styleButton(txt_in, new Color(52, 152, 219), Color.WHITE);     // Xuất PDF: xanh dương
        addHoverEffect(txt_in, new Color(52, 152, 219), new Color(41, 128, 185), Color.WHITE, Color.WHITE);
        styleButton(txt_xoa, new Color(231, 76, 60), Color.WHITE);     // Xóa: đỏ
        addHoverEffect(txt_xoa, new Color(231, 76, 60), new Color(192, 57, 43), Color.WHITE, Color.WHITE);
       
        // Custom JTable
        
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
    
    
     private void loadPhieuNhap() {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("Mã Phiếu");
    model.addColumn("Người Nhập");
    model.addColumn("Nhà Cung Cấp");
    model.addColumn("Tổng Tiền");
    model.addColumn("Ngày Nhập");

    String sql = "SELECT ma_phieu, nguoi_nhap, nha_cung_cap, tong_tien, ngay_nhap " +
                 "FROM phieunhap ORDER BY ngay_nhap DESC";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        java.text.NumberFormat nf = java.text.NumberFormat.getInstance(new java.util.Locale("vi", "VN"));
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        while (rs.next()) {
            String maPhieu = rs.getString("ma_phieu");
            String nguoiNhap = rs.getString("nguoi_nhap");
            String nhaCungCap = rs.getString("nha_cung_cap");
            double tongTien = rs.getDouble("tong_tien");
            Timestamp ngayNhap = rs.getTimestamp("ngay_nhap");
            String ngayStr = ngayNhap != null ? sdf.format(ngayNhap) : "";

            String tongTienStr = nf.format(tongTien) + " đ"; // Format hiển thị
            model.addRow(new Object[]{maPhieu, nguoiNhap, nhaCungCap, tongTienStr, ngayStr});
        }

        txt_bang.setModel(model);

    } catch (SQLException ex) {
        ex.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Lỗi khi load dữ liệu phiếu nhập: " + ex.getMessage());
    }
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
        txt_NhapKho1 = new javax.swing.JButton();
        txt_NhapKho = new javax.swing.JButton();
        txt_XuatKho = new javax.swing.JButton();
        txt_Kho = new javax.swing.JButton();
        txt_NCC = new javax.swing.JButton();
        txt_QuanLyHH = new javax.swing.JButton();
        txt_QuanLyNV = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_bang = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        txt_tao = new javax.swing.JButton();
        txt_in = new javax.swing.JButton();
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
                    .addComponent(txt_hoten, javax.swing.GroupLayout.DEFAULT_SIZE, 221, Short.MAX_VALUE)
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

        txt_NhapKho1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NhapKho1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/house3.png"))); // NOI18N
        txt_NhapKho1.setText("Trang Chủ");
        txt_NhapKho1.setToolTipText("");
        txt_NhapKho1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NhapKho1ActionPerformed(evt);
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

        txt_Kho.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_Kho.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/warehouse.png"))); // NOI18N
        txt_Kho.setText("Kho Chứa");
        txt_Kho.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_KhoActionPerformed(evt);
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
            .addComponent(txt_NhapKho1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_XuatKho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_QuanLyHH, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_Kho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_QuanLyNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NhapKho1, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NhapKho, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_XuatKho, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_Kho, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        txt_tao.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_tao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/add (1).png"))); // NOI18N
        txt_tao.setText("Tạo");
        txt_tao.setBorderPainted(false);
        txt_tao.setContentAreaFilled(false);
        txt_tao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_taoActionPerformed(evt);
            }
        });

        txt_in.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_in.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/receipt.png"))); // NOI18N
        txt_in.setText("In Phiếu");
        txt_in.setBorderPainted(false);
        txt_in.setContentAreaFilled(false);
        txt_in.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_inActionPerformed(evt);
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

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Lịch Sử Nhập Hàng");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(txt_tao)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_xoa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_in, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(332, 332, 332)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 458, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(413, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_in)
                    .addComponent(txt_xoa)
                    .addComponent(txt_tao))
                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 622, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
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
        public void exportPhieuNhapPDF(String maPhieu) {
    Connection conn = null;
    Document document = new Document(PageSize.A4, 40, 40, 40, 40);

    try {
        conn = DatabaseConnection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Không kết nối được CSDL!");
            return;
        }

        // Chọn file lưu
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Lưu phiếu nhập");
        int result = chooser.showSaveDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) return;
        String filePath = chooser.getSelectedFile().getAbsolutePath();
        if (!filePath.endsWith(".pdf")) filePath += ".pdf";

        // Font Unicode (tiếng Việt)
        BaseFont bf = BaseFont.createFont("C:/Windows/Fonts/arial.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        Font fontTitle = new Font(bf, 16, Font.BOLD);
        Font fontNormal = new Font(bf, 12, Font.NORMAL);
        Font fontBold = new Font(bf, 12, Font.BOLD);

        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        // ===== Thông tin phiếu nhập =====
        String sqlPhieu = "SELECT ma_phieu, nguoi_nhap, nha_cung_cap, tong_tien, ngay_nhap " +
                          "FROM phieunhap WHERE ma_phieu = ?";
        boolean found = false;
        try (PreparedStatement ps = conn.prepareStatement(sqlPhieu)) {
            ps.setString(1, maPhieu);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    found = true;
                    Paragraph title = new Paragraph("PHIẾU NHẬP HÀNG", fontTitle);
                    title.setAlignment(Element.ALIGN_CENTER);
                    document.add(title);
                    document.add(new Paragraph(" "));

                    document.add(new Paragraph("Mã phiếu: " + rs.getString("ma_phieu"), fontNormal));
                    document.add(new Paragraph("Người nhập: " + rs.getString("nguoi_nhap"), fontNormal));
                    document.add(new Paragraph("Nhà cung cấp: " + rs.getString("nha_cung_cap"), fontNormal));
                    document.add(new Paragraph("Ngày nhập: " + rs.getTimestamp("ngay_nhap"), fontNormal));
                    document.add(new Paragraph("Tổng tiền: " +
                            NumberFormat.getInstance(new Locale("vi", "VN"))
                                    .format(rs.getDouble("tong_tien")) + " đ", fontBold));
                    document.add(new Paragraph(" "));
                }
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy phiếu: " + maPhieu);
            document.close();
            return;
        }

        // ===== Bảng chi tiết phiếu nhập =====
        String sqlCT = "SELECT ten_hang, don_gia, so_luong, thanh_tien " +
                       "FROM ctphieunhap WHERE ma_phieu = ?";
        try (PreparedStatement psCT = conn.prepareStatement(sqlCT)) {
            psCT.setString(1, maPhieu);
            try (ResultSet rsCT = psCT.executeQuery()) {
                PdfPTable table = new PdfPTable(4);
                table.setWidthPercentage(100);
                table.setWidths(new float[]{5, 3, 2, 3});

                // Header
                String[] headers = {"Tên sản phẩm", "Giá", "Số lượng", "Thành tiền"};
                for (String h : headers) {
                    PdfPCell cell = new PdfPCell(new Phrase(h, fontBold));
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                    table.addCell(cell);
                }

                // Data
                while (rsCT.next()) {
                    table.addCell(new Phrase(rsCT.getString("ten_hang"), fontNormal));
                    table.addCell(new Phrase(
                            NumberFormat.getInstance(new Locale("vi", "VN"))
                                    .format(rsCT.getDouble("don_gia")) + " đ", fontNormal));
                    table.addCell(new Phrase(String.valueOf(rsCT.getInt("so_luong")), fontNormal));
                    table.addCell(new Phrase(
                            NumberFormat.getInstance(new Locale("vi", "VN"))
                                    .format(rsCT.getDouble("thanh_tien")) + " đ", fontNormal));
                }

                document.add(table);
            }
        }

        // ===== Thêm phần ký =====
        document.add(new Paragraph(" ")); // khoảng trắng
        document.add(new Paragraph(" "));

        PdfPTable signTable = new PdfPTable(2); // 2 cột: Người giao, Người nhận
        signTable.setWidthPercentage(100);
        signTable.setWidths(new float[]{1, 1});

        // Header ký
        PdfPCell cell1 = new PdfPCell(new Phrase("Người giao", fontBold));
        cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell1.setBorder(PdfPCell.NO_BORDER);
        signTable.addCell(cell1);

        PdfPCell cell2 = new PdfPCell(new Phrase("Người nhận", fontBold));
        cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell2.setBorder(PdfPCell.NO_BORDER);
        signTable.addCell(cell2);

        // Dòng để ký
        PdfPCell cell3 = new PdfPCell(new Phrase("\n\n\n\n")); // khoảng trống ký
        cell3.setBorder(PdfPCell.NO_BORDER);
        signTable.addCell(cell3);

        PdfPCell cell4 = new PdfPCell(new Phrase("\n\n\n\n"));
        cell4.setBorder(PdfPCell.NO_BORDER);
        signTable.addCell(cell4);

        document.add(signTable);

        document.close();
        JOptionPane.showMessageDialog(this, "Xuất PDF thành công: " + filePath);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Lỗi xuất PDF: " + e.getMessage());
        e.printStackTrace();
    } finally {
        if (conn != null) try { conn.close(); } catch (SQLException ex) { ex.printStackTrace(); }
    }
}



    private void txt_NhapKho1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NhapKho1ActionPerformed
        Trang_Chu GoForm = new Trang_Chu(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_NhapKho1ActionPerformed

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

    private void txt_KhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_KhoActionPerformed
        Kho_Hang GoForm = new Kho_Hang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_KhoActionPerformed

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
        this.dispose(); // đóng trang hiện tại// TODO add your handling code here:
    }//GEN-LAST:event_txt_QuanLyNVActionPerformed

    private void txt_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_xoaActionPerformed
        int row = txt_bang.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phiếu nhập để xóa!");
            return;
        }

        String maPhieu = txt_bang.getValueAt(row, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc muốn xóa phiếu nhập: " + maPhieu + "?",
            "Xác nhận xóa", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false); // bắt đầu transaction

            // Xóa chi tiết phiếu nhập trước
            String sqlCT = "DELETE FROM ctphieunhap WHERE ma_phieu = ?";
            try (PreparedStatement psCT = conn.prepareStatement(sqlCT)) {
                psCT.setString(1, maPhieu);
                psCT.executeUpdate();
            }

            // Xóa phiếu nhập
            String sqlPhieu = "DELETE FROM phieunhap WHERE ma_phieu = ?";
            try (PreparedStatement psPhieu = conn.prepareStatement(sqlPhieu)) {
                psPhieu.setString(1, maPhieu);
                psPhieu.executeUpdate();
            }

            conn.commit(); // commit transaction

            JOptionPane.showMessageDialog(this, "Xóa phiếu nhập thành công!");
            loadPhieuNhap(); // load lại bảng
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa phiếu nhập: " + ex.getMessage());
        }
    }//GEN-LAST:event_txt_xoaActionPerformed

    private void txt_inActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_inActionPerformed
        try {
            // Lấy hàng đang chọn
            int row = txt_bang.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn một phiếu nhập trong bảng trước khi in!");
                return;
            }

            // Lấy mã phiếu từ cột 0 (giả sử cột đầu tiên trong bảng là ma_phieu)
            String maPhieu = txt_bang.getValueAt(row, 0).toString();

            // Gọi hàm export PDF
            exportPhieuNhapPDF(maPhieu);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Lỗi khi in phiếu: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_txt_inActionPerformed

    private void txt_taoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_taoActionPerformed
        Tao_PhieuNhap GoForm = new Tao_PhieuNhap(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_taoActionPerformed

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
    private javax.swing.JButton txt_Kho;
    private javax.swing.JButton txt_NCC;
    private javax.swing.JButton txt_NhapKho;
    private javax.swing.JButton txt_NhapKho1;
    private javax.swing.JButton txt_QuanLyHH;
    private javax.swing.JButton txt_QuanLyNV;
    private javax.swing.JButton txt_XuatKho;
    private javax.swing.JTable txt_bang;
    private javax.swing.JLabel txt_hoten;
    private javax.swing.JButton txt_in;
    private javax.swing.JLabel txt_role;
    private javax.swing.JButton txt_tao;
    private javax.swing.JButton txt_xoa;
    // End of variables declaration//GEN-END:variables
}
