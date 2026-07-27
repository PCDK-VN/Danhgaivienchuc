package MODEL;

public class ThongKe {
    private String xepLoai;
    private int soLuong;

    public ThongKe() {}

    public ThongKe(String xepLoai, int soLuong) {
        this.xepLoai = xepLoai;
        this.soLuong = soLuong;
    }

    public String getXepLoai() { return xepLoai; }
    public void setXepLoai(String xepLoai) { this.xepLoai = xepLoai; }
    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
}