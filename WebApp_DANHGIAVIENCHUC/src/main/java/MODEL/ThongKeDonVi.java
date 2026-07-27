package MODEL;

public class ThongKeDonVi {
    private String tenDonVi;
    private int htXuatSac;
    private int htTot;
    private int hoanThanh;
    private int khongHoanThanh;
    private String ghiChu;

    public ThongKeDonVi() {}

    public ThongKeDonVi(String tenDonVi, int htXuatSac, int htTot, int hoanThanh, int khongHoanThanh, String ghiChu) {
        this.tenDonVi = tenDonVi;
        this.htXuatSac = htXuatSac;
        this.htTot = htTot;
        this.hoanThanh = hoanThanh;
        this.khongHoanThanh = khongHoanThanh;
        this.ghiChu = ghiChu;
    }

    public String getTenDonVi() { return tenDonVi; }
    public void setTenDonVi(String tenDonVi) { this.tenDonVi = tenDonVi; }
    public int getHtXuatSac() { return htXuatSac; }
    public void setHtXuatSac(int htXuatSac) { this.htXuatSac = htXuatSac; }
    public int getHtTot() { return htTot; }
    public void setHtTot(int htTot) { this.htTot = htTot; }
    public int getHoanThanh() { return hoanThanh; }
    public void setHoanThanh(int hoanThanh) { this.hoanThanh = hoanThanh; }
    public int getKhongHoanThanh() { return khongHoanThanh; }
    public void setKhongHoanThanh(int khongHoanThanh) { this.khongHoanThanh = khongHoanThanh; }
    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }
}