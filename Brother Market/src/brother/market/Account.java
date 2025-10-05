package brother.market;




public class Account {
    private int id;
    private String username;
    private String password;
    private String role;
    private String hoten;
    private String sdt;
    private String diachi;

    // Constructor mặc định (rỗng) — thêm cái này
    public Account() {
    }

    // Constructor đầy đủ
    public Account(int id, String username, String password, String role, String hoten, String sdt, String diachi) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.hoten = hoten;
        this.sdt = sdt;
        this.diachi = diachi;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }


}