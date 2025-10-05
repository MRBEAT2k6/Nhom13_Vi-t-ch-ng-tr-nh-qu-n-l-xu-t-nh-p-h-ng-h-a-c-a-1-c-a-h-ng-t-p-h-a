
package brother.market;

import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Date;
import java.text.SimpleDateFormat;

import javax.swing.JOptionPane;

import javax.swing.table.DefaultTableModel;

public class Tao_PhieuNhap extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Tao_PhieuNhap.class.getName());
    private Account account;

    
    private void styleButton(JButton btn, Color bg, Color fg) {
    btn.setFocusPainted(false);
    btn.setContentAreaFilled(true);   // cho phép tô màu nền
    btn.setOpaque(true);              // đảm bảo màu nền hiện rõ
    btn.setBackground(bg);            // màu nền
    btn.setForeground(fg);            // màu chữ
    btn.setBorderPainted(false);      // bỏ viền
}
   public Tao_PhieuNhap(Account acc) {
    initComponents();
    this.account = acc;

    loadKhoHang();
    loadListHH();
    loadNhaCungCap();

    this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);

    txt_hoten.setText(acc.getHoten());
    txt_role.setText(acc.getRole());
    txt_User.setText(acc.getHoten());
    txt_User.setEditable(false);

    txt_MaHH.setEditable(false);
    txt_TenHH.setEditable(false);
    txt_LoaiHH.setEditable(false);
    txt_GiaNhap.setEditable(false);
    txt_SoLuong.setEditable(false);

    txt_QuanLyNV.setVisible("admin".equalsIgnoreCase(account.getRole()));

    Date now = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    txt_NgayNhap.setText(sdf.format(now));
    txt_NgayNhap.setEditable(false);

    txt_HangHoa.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int row = txt_HangHoa.getSelectedRow();
            if (row >= 0) {
                String maHH = txt_HangHoa.getValueAt(row, 0).toString();
                String tenHH = txt_HangHoa.getValueAt(row, 1).toString();
                String giaNhap = txt_HangHoa.getValueAt(row, 2).toString();
                String loaiHH = txt_HangHoa.getValueAt(row, 3).toString();

                txt_MaHH.setText(maHH);
                txt_TenHH.setText(tenHH);
                txt_LoaiHH.setText(loaiHH);
                txt_GiaNhap.setText(giaNhap);
                txt_SoLuong.setEditable(true);
                txt_SoLuong.setText("");
                txt_SoLuong.requestFocus();
            }
        }
    });

}

private void loadKhoHang() {
    try {
        // Tạo model mới và khóa không cho sửa
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho người dùng sửa dữ liệu trực tiếp
            }
        };

        // Đặt tiêu đề cột
        model.setColumnIdentifiers(new Object[]{
            "Mã hàng", "Tên hàng", "Đơn giá", "Loại hàng"
        });

        // Gán model cho JTable
        txt_HangHoa.setModel(model);

        // Gọi DAO để load dữ liệu từ CSDL vào bảng
        HangHoaDao hangHoaDao = new HangHoaDao();
        hangHoaDao.loadHangHoaTable(txt_HangHoa);

        // Định dạng tiền tệ kiểu Việt Nam
        Locale localeVN = new Locale("vi", "VN");
        NumberFormat currencyVN = NumberFormat.getInstance(localeVN);

        DefaultTableModel loadedModel = (DefaultTableModel) txt_HangHoa.getModel();

        // Duyệt qua các dòng để format lại cột Đơn giá
        for (int i = 0; i < loadedModel.getRowCount(); i++) {
            Object value = loadedModel.getValueAt(i, 2); // Cột 2 = Đơn giá
            if (value != null) {
                try {
                    double donGia = Double.parseDouble(value.toString());
                    loadedModel.setValueAt(currencyVN.format(donGia) + " đ", i, 2);
                } catch (NumberFormatException ex) {
                    // Nếu dữ liệu không phải số thì giữ nguyên
                }
            }
        }

        // Căn chỉnh độ rộng cột cho đẹp hơn
        txt_HangHoa.getColumnModel().getColumn(0).setPreferredWidth(100); // Mã hàng
        txt_HangHoa.getColumnModel().getColumn(1).setPreferredWidth(200); // Tên hàng
        txt_HangHoa.getColumnModel().getColumn(2).setPreferredWidth(120); // Đơn giá
        txt_HangHoa.getColumnModel().getColumn(3).setPreferredWidth(150); // Loại hàng

        // Không cho kéo thay đổi kích thước cột
        txt_HangHoa.getTableHeader().setReorderingAllowed(false);
        txt_HangHoa.getTableHeader().setResizingAllowed(false);

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu hàng hóa: " + e.getMessage());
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

private void loadNhaCungCap() {
    // Xóa dữ liệu cũ trong combobox
    txt_NhaCungCap.removeAllItems();

    // Gọi DAO để lấy dữ liệu NCC
    NCCDao nccDao = new NCCDao();
    java.util.List<String> dsNCC = nccDao.getAllTenNCC();  // hàm này phải có trong NCCDao

    // Đổ dữ liệu vào combobox
    for (String ncc : dsNCC) {
        txt_NhaCungCap.addItem(ncc);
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
        txt_NhapH = new javax.swing.JButton();
        txt_XuatHang = new javax.swing.JButton();
        txt_NCC = new javax.swing.JButton();
        txt_QuanLyHH = new javax.swing.JButton();
        txt_QuanLyNV = new javax.swing.JButton();
        txt_NhapKho1 = new javax.swing.JButton();
        txt_KhoChua = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_HangHoa = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_Them = new javax.swing.JButton();
        txt_xoa = new javax.swing.JButton();
        txt_Sua = new javax.swing.JButton();
        txt_SoLuong = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txt_MaHH = new javax.swing.JTextField();
        txt_TenHH = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txt_GiaNhap = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txt_LoaiHH = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_ListHH = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        txt_IDPhieu = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txt_User = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txt_NhaCungCap = new javax.swing.JComboBox<>();
        txt_tittle = new javax.swing.JLabel();
        txt_NhapHang = new javax.swing.JButton();
        txt_TongTien = new javax.swing.JLabel();
        txt_NgayNhap = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();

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

        txt_NhapKho1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NhapKho1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/house3.png"))); // NOI18N
        txt_NhapKho1.setText("Trang Chủ");
        txt_NhapKho1.setToolTipText("");
        txt_NhapKho1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NhapKho1ActionPerformed(evt);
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
            .addComponent(txt_NhapKho1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_KhoChua, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NhapKho1, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NhapH, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_XuatHang, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        txt_HangHoa.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(txt_HangHoa);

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

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Loại Hàng Hóa");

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

        txt_GiaNhap.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_GiaNhap.setToolTipText("");
        txt_GiaNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_GiaNhapActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Giá Nhập");
        jLabel7.setToolTipText("");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setText("Số lượng ");
        jLabel8.setToolTipText("");

        txt_LoaiHH.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_LoaiHH.setToolTipText("");
        txt_LoaiHH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_LoaiHHActionPerformed(evt);
            }
        });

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
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_LoaiHH, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txt_MaHH)
                                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(jLabel6))
                                        .addComponent(txt_SoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_TenHH)
                                    .addComponent(txt_GiaNhap)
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
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_GiaNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_LoaiHH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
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
        jLabel10.setText("Phiếu Nhập");

        txt_IDPhieu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_IDPhieu.setToolTipText("");
        txt_IDPhieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_IDPhieuActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setText("Người Nhập");

        txt_User.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_User.setToolTipText("");
        txt_User.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_UserActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setText("Nhà Cung Cấp");

        txt_NhaCungCap.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_NhaCungCap.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        txt_tittle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        txt_tittle.setForeground(new java.awt.Color(255, 51, 51));
        txt_tittle.setText("Tổng");

        txt_NhapHang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NhapHang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/check.png"))); // NOI18N
        txt_NhapHang.setText("Nhập Hàng");
        txt_NhapHang.setBorderPainted(false);
        txt_NhapHang.setContentAreaFilled(false);
        txt_NhapHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NhapHangActionPerformed(evt);
            }
        });

        txt_TongTien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_TongTien.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        txt_NgayNhap.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_NgayNhap.setToolTipText("");
        txt_NgayNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NgayNhapActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setText("Ngày Nhập");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_IDPhieu)
                    .addComponent(txt_User)
                    .addComponent(txt_NhaCungCap, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_NhapHang, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(txt_tittle, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_TongTien, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 17, Short.MAX_VALUE))
                    .addComponent(txt_NgayNhap)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addComponent(txt_NhaCungCap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NgayNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_tittle, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_TongTien, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NhapHang)
                .addGap(191, 191, 191))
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
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(56, Short.MAX_VALUE))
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

    private void txt_GiaNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_GiaNhapActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_GiaNhapActionPerformed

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
    // ==== LẤY DỮ LIỆU ====
    String maHang   = txt_MaHH.getText().trim();
    String tenHang  = txt_TenHH.getText().trim();
    String loaiHang = txt_LoaiHH.getText().trim();
    String soLuongStr = txt_SoLuong.getText().trim();
    String giaNhapStr = txt_GiaNhap.getText().trim();

    if (maHang.isEmpty() || tenHang.isEmpty() || loaiHang.isEmpty() || 
        soLuongStr.isEmpty() || giaNhapStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin hàng hóa!");
        return;
    }

    // ==== CHUYỂN ĐỔI ====
    giaNhapStr = giaNhapStr.replace(".", "")
                           .replace(",", "")
                           .replace("đ", "")
                           .trim();

    int soLuongMoi = Integer.parseInt(soLuongStr);
    double donGia = Double.parseDouble(giaNhapStr);

    if (soLuongMoi <= 0 || donGia <= 0) {
        JOptionPane.showMessageDialog(this, "Số lượng và đơn giá phải lớn hơn 0!");
        return;
    }

    NumberFormat currencyVN = NumberFormat.getInstance(new Locale("vi", "VN"));
    boolean daTonTai = false;

    // ==== KIỂM TRA HÀNG TRÙNG ====
    for (int i = 0; i < model.getRowCount(); i++) {
        String maHangTrongBang = model.getValueAt(i, 0).toString();
        if (maHang.equalsIgnoreCase(maHangTrongBang)) {
            // Nếu trùng mã hàng → cộng thêm số lượng
            int soLuongCu = Integer.parseInt(model.getValueAt(i, 3).toString());

            int soLuongMoiTong = soLuongCu + soLuongMoi;
            double thanhTienMoi = soLuongMoiTong * donGia;

            model.setValueAt(soLuongMoiTong, i, 3); // cập nhật số lượng
            model.setValueAt(currencyVN.format(donGia) + " đ", i, 4); // cập nhật đơn giá
            model.setValueAt(currencyVN.format(thanhTienMoi) + " đ", i, 5); // cập nhật thành tiền

            daTonTai = true;
            break;
        }
    }

    // ==== NẾU CHƯA CÓ THÌ THÊM MỚI ====
    if (!daTonTai) {
        double thanhTien = soLuongMoi * donGia;
        model.addRow(new Object[]{
            maHang,
            tenHang,
            loaiHang,
            soLuongMoi,
            currencyVN.format(donGia) + " đ",
            currencyVN.format(thanhTien) + " đ"
        });
    }

    // ==== CẬP NHẬT TỔNG TIỀN ====
    double tongTien = 0;
    for (int i = 0; i < model.getRowCount(); i++) {
        Object value = model.getValueAt(i, 5); // cột 5 = Thành tiền
        if (value != null) {
            try {
                String valStr = value.toString()
                                     .replace(".", "")
                                     .replace(",", "")
                                     .replace("đ", "")
                                     .trim();
                tongTien += Double.parseDouble(valStr);
            } catch (NumberFormatException ex) {
                // bỏ qua lỗi format
            }
        }
    }
    txt_TongTien.setText(currencyVN.format(tongTien) + " đ");

    // ==== RESET INPUT ====
    txt_MaHH.setText("");
    txt_TenHH.setText("");
    txt_LoaiHH.setText("");
    txt_SoLuong.setText("");
    txt_GiaNhap.setText("");
    txt_MaHH.requestFocus();

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Sai định dạng số ở Số lượng hoặc Đơn giá!");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Lỗi khi thêm hàng hóa: " + e.getMessage());
}
    }//GEN-LAST:event_txt_ThemActionPerformed

    private void txt_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_xoaActionPerformed
        DefaultTableModel model = (DefaultTableModel) txt_ListHH.getModel();
    int selectedRow = txt_ListHH.getSelectedRow();

    if (selectedRow >= 0) {
        // Xóa dòng
        model.removeRow(selectedRow);

        // Cập nhật lại tổng tiền
        double tongTien = 0;
        NumberFormat currencyVN = NumberFormat.getInstance(new Locale("vi", "VN"));
        for (int i = 0; i < model.getRowCount(); i++) {
            String valStr = model.getValueAt(i, 5).toString()
                                  .replace(".", "")
                                  .replace(",", "")
                                  .replace("đ", "")
                                  .trim();
            tongTien += Double.parseDouble(valStr);
        }
        txt_TongTien.setText(currencyVN.format(tongTien) + " đ");
    } else {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa!");
    }
    }//GEN-LAST:event_txt_xoaActionPerformed

    private void txt_QuanLyNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_QuanLyNVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_QuanLyNVActionPerformed

    private void txt_NhapKho1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NhapKho1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_NhapKho1ActionPerformed

    private void txt_KhoChuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_KhoChuaActionPerformed
        Kho_Hang FormCon = new Kho_Hang (account);
        FormCon.setLocationRelativeTo(this); // mở giữa màn hình
        FormCon.setVisible(true);
    }//GEN-LAST:event_txt_KhoChuaActionPerformed

    private void txt_LoaiHHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_LoaiHHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_LoaiHHActionPerformed

    private void txt_NhapHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NhapHangActionPerformed
            try {
    // --- 1. Lấy dữ liệu từ form ---
    String maPhieu = txt_IDPhieu.getText().trim();
    String nguoiNhap = txt_User.getText().trim();
    String nhaCungCap = txt_NhaCungCap.getSelectedItem() != null 
            ? txt_NhaCungCap.getSelectedItem().toString()
            : "";

    if (maPhieu.isEmpty() || nguoiNhap.isEmpty() || nhaCungCap.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin phiếu!");
        return;
    }

    // --- 2. Lấy dữ liệu JTable ---
    DefaultTableModel model = (DefaultTableModel) txt_ListHH.getModel();
    if (model.getRowCount() == 0) {
        JOptionPane.showMessageDialog(this, "❌ Chưa có hàng hóa trong phiếu nhập!");
        return;
    }

    PhieuNhapDao dao = new PhieuNhapDao();

    // --- 3. Kiểm tra trùng mã phiếu ---
    if (dao.maPhieuDaTonTai(maPhieu)) {
        JOptionPane.showMessageDialog(this, "❌ Mã phiếu nhập đã tồn tại!");
        return;
    }

    // --- 4. Lưu phiếu nhập (DAO tự tính tổng tiền) ---
    boolean success = dao.themPhieuNhapFull(maPhieu, nguoiNhap, nhaCungCap, model);

    if (success) {
        // --- 5. Hiển thị tổng tiền chuẩn ---
        double tongTien = dao.tinhTongTien(model);
        txt_TongTien.setText(dao.dinhDangTien(tongTien));

        JOptionPane.showMessageDialog(this, "✅ Nhập hàng thành công!");
        model.setRowCount(0); // Xóa bảng sau khi lưu
        txt_TongTien.setText("");
    } else {
        JOptionPane.showMessageDialog(this, "❌ Lỗi khi lưu phiếu nhập!");
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "⚠️ Lỗi khi lưu phiếu nhập: " + e.getMessage());
    e.printStackTrace();
}



    }//GEN-LAST:event_txt_NhapHangActionPerformed

    private void txt_UserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_UserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_UserActionPerformed

    private void txt_IDPhieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_IDPhieuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_IDPhieuActionPerformed

    private void txt_NgayNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NgayNhapActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_NgayNhapActionPerformed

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
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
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
    private javax.swing.JTextField txt_GiaNhap;
    private javax.swing.JTable txt_HangHoa;
    private javax.swing.JTextField txt_IDPhieu;
    private javax.swing.JButton txt_KhoChua;
    private javax.swing.JTable txt_ListHH;
    private javax.swing.JTextField txt_LoaiHH;
    private javax.swing.JTextField txt_MaHH;
    private javax.swing.JButton txt_NCC;
    private javax.swing.JTextField txt_NgayNhap;
    private javax.swing.JComboBox<String> txt_NhaCungCap;
    private javax.swing.JButton txt_NhapH;
    private javax.swing.JButton txt_NhapHang;
    private javax.swing.JButton txt_NhapKho1;
    private javax.swing.JButton txt_QuanLyHH;
    private javax.swing.JButton txt_QuanLyNV;
    private javax.swing.JTextField txt_SoLuong;
    private javax.swing.JButton txt_Sua;
    private javax.swing.JTextField txt_TenHH;
    private javax.swing.JButton txt_Them;
    private javax.swing.JLabel txt_TongTien;
    private javax.swing.JTextField txt_User;
    private javax.swing.JButton txt_XuatHang;
    private javax.swing.JLabel txt_hoten;
    private javax.swing.JLabel txt_role;
    private javax.swing.JLabel txt_tittle;
    private javax.swing.JButton txt_xoa;
    // End of variables declaration//GEN-END:variables
}
