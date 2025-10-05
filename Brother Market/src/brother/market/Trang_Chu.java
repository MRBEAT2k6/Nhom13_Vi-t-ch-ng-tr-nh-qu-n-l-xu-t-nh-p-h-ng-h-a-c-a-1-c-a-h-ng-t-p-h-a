/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package brother.market;

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class Trang_Chu extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Trang_Chu.class.getName());

     private Account account;

    private Trang_Chu() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    private void styleButton(JButton btn, Color bg, Color fg) {
    btn.setFocusPainted(false);
    btn.setContentAreaFilled(true);   // cho phép tô màu nền
    btn.setOpaque(true);              // đảm bảo màu nền hiện rõ
    btn.setBackground(bg);            // màu nền
    btn.setForeground(fg);            // màu chữ
    btn.setBorderPainted(false);      // bỏ viền
}
    
public Trang_Chu(Account acc) {
    initComponents();
    this.setLocationRelativeTo(null);
    this.account = acc;
        
           // Hiển thị họ tên
    txt_ten.setText(acc.getHoten());

    // Hiển thị role trực tiếp từ DB
    txt_role.setText(acc.getRole());


    // Chỉ admin mới thấy nút quản lý nhân viên
    if (!"admin".equalsIgnoreCase(account.getRole())) {
        txt_QuanLyNV.setVisible(false);
    }

    // Scale ảnh sau khi form đã khởi tạo
    java.awt.Image originalImage = new javax.swing.ImageIcon(
            getClass().getResource("/brother/market/img/PosterTrangChu.jpeg")
    ).getImage();

    java.awt.Image scaledImage = originalImage.getScaledInstance(
            txt_poster.getWidth(),
            txt_poster.getHeight(),
            java.awt.Image.SCALE_SMOOTH
    );

    txt_poster.setIcon(new javax.swing.ImageIcon(scaledImage));
}
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txt_ten = new javax.swing.JLabel();
        txt_role = new javax.swing.JLabel();
        txt_TrangChu = new javax.swing.JButton();
        txt_NhapKho = new javax.swing.JButton();
        txt_XuatKho = new javax.swing.JButton();
        txt_KhoChua = new javax.swing.JButton();
        txt_NCC = new javax.swing.JButton();
        txt_QuanLyHH = new javax.swing.JButton();
        txt_QuanLyNV = new javax.swing.JButton();
        txt_poster = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setForeground(new java.awt.Color(204, 204, 204));

        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/profile.png"))); // NOI18N

        txt_ten.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_ten.setText("Nguyen Dinh Manh");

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
                    .addComponent(txt_ten, javax.swing.GroupLayout.DEFAULT_SIZE, 222, Short.MAX_VALUE)
                    .addComponent(txt_role, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txt_ten)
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

        txt_KhoChua.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_KhoChua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/warehouse.png"))); // NOI18N
        txt_KhoChua.setText("Kho Chứa");
        txt_KhoChua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_KhoChuaActionPerformed(evt);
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

        txt_poster.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/PosterTrangChu.jpeg"))); // NOI18N
        txt_poster.setPreferredSize(new java.awt.Dimension(1286, 850));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(txt_poster, javax.swing.GroupLayout.PREFERRED_SIZE, 1036, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(txt_poster, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_TrangChuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_TrangChuActionPerformed
        Trang_Chu GoForm = new Trang_Chu(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
        this.setLocationRelativeTo(null);
        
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

    private void txt_KhoChuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_KhoChuaActionPerformed
        Kho_Hang GoForm = new Kho_Hang(account);
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_KhoChuaActionPerformed

    private void txt_NCCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NCCActionPerformed
        Nha_Cung_Cap  GoForm = new Nha_Cung_Cap(account);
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
        java.awt.EventQueue.invokeLater(() -> new Trang_Chu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton txt_KhoChua;
    private javax.swing.JButton txt_NCC;
    private javax.swing.JButton txt_NhapKho;
    private javax.swing.JButton txt_QuanLyHH;
    private javax.swing.JButton txt_QuanLyNV;
    private javax.swing.JButton txt_TrangChu;
    private javax.swing.JButton txt_XuatKho;
    private javax.swing.JLabel txt_poster;
    private javax.swing.JLabel txt_role;
    private javax.swing.JLabel txt_ten;
    // End of variables declaration//GEN-END:variables
}
