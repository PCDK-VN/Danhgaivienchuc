package MODEL;

public class PhieuDanhGia {
    private String msvc;
    private float diemA1, diemA2, diemA3, diemA4;
    private float diemB1, diemB2_1, diemB2_2, diemB2_3, diemB2_4;
    private float diemC, tongDiem;
    private String xepLoai;

    public PhieuDanhGia() {}

    public PhieuDanhGia(String msvc, float diemA1, float diemA2, float diemA3, float diemA4, float diemB1, float diemB2_1, float diemB2_2, float diemB2_3, float diemB2_4, float diemC, float tongDiem, String xepLoai) {
        this.msvc = msvc; this.diemA1 = diemA1; this.diemA2 = diemA2; this.diemA3 = diemA3; this.diemA4 = diemA4;
        this.diemB1 = diemB1; this.diemB2_1 = diemB2_1; this.diemB2_2 = diemB2_2; this.diemB2_3 = diemB2_3; this.diemB2_4 = diemB2_4;
        this.diemC = diemC; this.tongDiem = tongDiem; this.xepLoai = xepLoai;
    }

    // Nhấn Alt + Insert để Generate toàn bộ Getter và Setter ở đây nhé!
    public float getDiemA1() { return diemA1; } public void setDiemA1(float diemA1) { this.diemA1 = diemA1; }
    public float getDiemA2() { return diemA2; } public void setDiemA2(float diemA2) { this.diemA2 = diemA2; }
    public float getDiemA3() { return diemA3; } public void setDiemA3(float diemA3) { this.diemA3 = diemA3; }
    public float getDiemA4() { return diemA4; } public void setDiemA4(float diemA4) { this.diemA4 = diemA4; }
    public float getDiemB1() { return diemB1; } public void setDiemB1(float diemB1) { this.diemB1 = diemB1; }
    public float getDiemB2_1() { return diemB2_1; } public void setDiemB2_1(float diemB2_1) { this.diemB2_1 = diemB2_1; }
    public float getDiemB2_2() { return diemB2_2; } public void setDiemB2_2(float diemB2_2) { this.diemB2_2 = diemB2_2; }
    public float getDiemB2_3() { return diemB2_3; } public void setDiemB2_3(float diemB2_3) { this.diemB2_3 = diemB2_3; }
    public float getDiemB2_4() { return diemB2_4; } public void setDiemB2_4(float diemB2_4) { this.diemB2_4 = diemB2_4; }
    public float getDiemC() { return diemC; } public void setDiemC(float diemC) { this.diemC = diemC; }
    public float getTongDiem() { return tongDiem; } public void setTongDiem(float tongDiem) { this.tongDiem = tongDiem; }
    public String getXepLoai() { return xepLoai; } public void setXepLoai(String xepLoai) { this.xepLoai = xepLoai; }
}