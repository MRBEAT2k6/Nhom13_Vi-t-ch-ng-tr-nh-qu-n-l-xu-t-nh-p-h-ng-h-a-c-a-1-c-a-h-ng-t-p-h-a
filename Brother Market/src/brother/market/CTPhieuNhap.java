package brother.market;

import java.util.Date;

public class CTPhieuNhap {
    private int id;
    private String maPhieu;      
    private String maHang;
    private int soLuong;
    private double donGia;
    private double thanhTien;
    private String nhaCungCap;
    private Date ngayNhap;

    // Constructor
    public CTPhieuNhap(int id, String maPhieu, String maHang, int soLuong, double donGia, double thanhTien, String nhaCungCap, Date ngayNhap) {
        this.id = id;
        this.maPhieu = maPhieu;
        this.maHang = maHang;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
        this.nhaCungCap = nhaCungCap;
        this.ngayNhap = ngayNhap;
    }

    public int getId() {
        return id;
    }

    public String getMaPhieu() {
        return maPhieu;
    }

    public String getMaHang() {
        return maHang;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public Date getNgayNhap() {
        return ngayNhap;
    }

    
}
