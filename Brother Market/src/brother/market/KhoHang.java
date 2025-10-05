package brother.market;

public class KhoHang {
    private int id;
    private String maHang;
    private String tenHang;
    private int soLuong;

    // Constructor
    public KhoHang(int id, String maHang, String tenHang, int soLuong) {
        this.id = id;
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.soLuong = soLuong;
    }

    // Getter Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    
}
