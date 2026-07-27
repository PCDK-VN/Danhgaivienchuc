package MODEL;

public class ChiTietKeHoach {
    private int id;
    private String mskhvc;
    private String muc;
    private String congviec;
    private String kehoachthuchien;
    private String chitieu;
    private String thoigiankh;
    private String sanphamkh;
    private String ghichu;
    private String kiemtra;

    // --- HAI BIẾN MỚI CHO TRANG THỰC HIỆN ---
    private String ketqua;
    private String minhchung;

    public ChiTietKeHoach() {}

    public ChiTietKeHoach(int id, String mskhvc, String muc, String congviec, String kehoachthuchien, String chitieu, String thoigiankh, String sanphamkh, String ghichu, String kiemtra, String ketqua, String minhchung) {
        this.id = id;
        this.mskhvc = mskhvc;
        this.muc = muc;
        this.congviec = congviec;
        this.kehoachthuchien = kehoachthuchien;
        this.chitieu = chitieu;
        this.thoigiankh = thoigiankh;
        this.sanphamkh = sanphamkh;
        this.ghichu = ghichu;
        this.kiemtra = kiemtra;
        this.ketqua = ketqua;
        this.minhchung = minhchung;
    }

    // Các hàm Getter/Setter bắt buộc
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMskhvc() { return mskhvc; }
    public void setMskhvc(String mskhvc) { this.mskhvc = mskhvc; }
    public String getMuc() { return muc; }
    public void setMuc(String muc) { this.muc = muc; }
    public String getCongviec() { return congviec; }
    public void setCongviec(String congviec) { this.congviec = congviec; }
    public String getKehoachthuchien() { return kehoachthuchien; }
    public void setKehoachthuchien(String kehoachthuchien) { this.kehoachthuchien = kehoachthuchien; }
    public String getChitieu() { return chitieu; }
    public void setChitieu(String chitieu) { this.chitieu = chitieu; }
    public String getThoigiankh() { return thoigiankh; }
    public void setThoigiankh(String thoigiankh) { this.thoigiankh = thoigiankh; }
    public String getSanphamkh() { return sanphamkh; }
    public void setSanphamkh(String sanphamkh) { this.sanphamkh = sanphamkh; }
    public String getGhichu() { return ghichu; }
    public void setGhichu(String ghichu) { this.ghichu = ghichu; }
    public String getKiemtra() { return kiemtra; }
    public void setKiemtra(String kiemtra) { this.kiemtra = kiemtra; }
    public String getKetqua() { return ketqua; }
    public void setKetqua(String ketqua) { this.ketqua = ketqua; }
    public String getMinhchung() { return minhchung; }
    public void setMinhchung(String minhchung) { this.minhchung = minhchung; }
}