package MODEL;

public class VienChuc {
    private String msvc;
    private String hoten;
    private String ten;      // Dùng làm Tài khoản đăng nhập
    private String matkhau;
    private String msdonvi;
    private String mschucvu;
    private String quyen;

    public VienChuc() {
    }

    // Constructor dùng cho lúc Lấy dữ liệu Đăng nhập
    public VienChuc(String msvc, String hoten, String ten, String matkhau, String quyen) {
        this.msvc = msvc;
        this.hoten = hoten;
        this.ten = ten;
        this.matkhau = matkhau;
        this.quyen = quyen;
    }

    public String getMsvc() { return msvc; }
    public void setMsvc(String msvc) { this.msvc = msvc; }
    public String getHoten() { return hoten; }
    public void setHoten(String hoten) { this.hoten = hoten; }
    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }
    public String getMatkhau() { return matkhau; }
    public void setMatkhau(String matkhau) { this.matkhau = matkhau; }
    public String getMsdonvi() { return msdonvi; }
    public void setMsdonvi(String msdonvi) { this.msdonvi = msdonvi; }
    public String getMschucvu() { return mschucvu; }
    public void setMschucvu(String mschucvu) { this.mschucvu = mschucvu; }
    public String getQuyen() { return quyen; }
    public void setQuyen(String quyen) { this.quyen = quyen; }
}