package iuh.oop.sc.tuan2c123;

public class SinhVien {
	private int maSV;
    private String hoTen;
    private float diemLT;
    private float diemTH;

    // Constructor mặc định
    public SinhVien() {
        this.maSV = 0;
        this.hoTen = "";
        this.diemLT = 0;
        this.diemTH = 0;
    }

    // Constructor đủ tham số
    public SinhVien(int ma, String ten, float lt, float th) {
        this.maSV = ma;
        this.hoTen = ten;
        this.diemLT = lt;
        this.diemTH = th;
    }

    // Getter & Setter
    public int getMaSV() { return maSV; }
    public void setMaSV(int ma) { this.maSV = ma; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String ten) { this.hoTen = ten; }

    public float getDiemLT() { return diemLT; }
    public void setDiemLT(float lt) { this.diemLT = lt; }

    public float getDiemTH() { return diemTH; }
    public void setDiemTH(float th) { this.diemTH = th; }

    public float tinhDTB() {
        return (diemLT + diemTH) / 2;
    }

    @Override
    public String toString() {
        return String.format("%-10d %-30s %5.2f %5.2f %5.2f",
                maSV, hoTen, diemLT, diemTH, tinhDTB());
    }
}
