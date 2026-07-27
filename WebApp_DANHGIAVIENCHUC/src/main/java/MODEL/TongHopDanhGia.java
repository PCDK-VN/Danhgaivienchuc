package MODEL;

public class TongHopDanhGia {
    private String hoTen;
    private String donVi;
    private String chucVu;
    private String khGiangDay;
    private String thGiangDay;
    private String khNckh;
    private String thNckh;
    private float chamDiem;
    private String xepLoai;

    public TongHopDanhGia() {}

    public TongHopDanhGia(String hoTen, String donVi, String chucVu, String khGiangDay, String thGiangDay, String khNckh, String thNckh, float chamDiem, String xepLoai) {
        this.hoTen = hoTen;
        this.donVi = donVi;
        this.chucVu = chucVu;
        this.khGiangDay = khGiangDay;
        this.thGiangDay = thGiangDay;
        this.khNckh = khNckh;
        this.thNckh = thNckh;
        this.chamDiem = chamDiem;
        this.xepLoai = xepLoai;
    }

    // Bạn nhấn Alt + Insert để tạo Getter và Setter cho tất cả các biến ở đây nhé
    public String getHoTen() { return hoTen; } public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getDonVi() { return donVi; } public void setDonVi(String donVi) { this.donVi = donVi; }
    public String getChucVu() { return chucVu; } public void setChucVu(String chucVu) { this.chucVu = chucVu; }
    public String getKhGiangDay() { return khGiangDay; } public void setKhGiangDay(String khGiangDay) { this.khGiangDay = khGiangDay; }
    public String getThGiangDay() { return thGiangDay; } public void setThGiangDay(String thGiangDay) { this.thGiangDay = thGiangDay; }
    public String getKhNckh() { return khNckh; } public void setKhNckh(String khNckh) { this.khNckh = khNckh; }
    public String getThNckh() { return thNckh; } public void setThNckh(String thNckh) { this.thNckh = thNckh; }
    public float getChamDiem() { return chamDiem; } public void setChamDiem(float chamDiem) { this.chamDiem = chamDiem; }
    public String getXepLoai() { return xepLoai; } public void setXepLoai(String xepLoai) { this.xepLoai = xepLoai; }
}