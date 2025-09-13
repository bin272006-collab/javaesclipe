package iuh.oop.sc.tuan2c123;

public class Vehicle {
	private String chuXe;
    private String loaiXe;
    private double triGia;
    private int dungTich;

    public Vehicle(String chuXe, String loaiXe, double triGia, int dungTich) {
        this.chuXe = chuXe;
        this.loaiXe = loaiXe;
        this.triGia = triGia;
        this.dungTich = dungTich;
    }

    public double tinhThue() {
        if (dungTich < 100)
            return triGia * 0.01;
        else if (dungTich <= 200)
            return triGia * 0.03;
        else
            return triGia * 0.05;
    }

    @Override
    public String toString() {
        return String.format("%-20s %-15s %10d %15.2f %15.2f",
                chuXe, loaiXe, dungTich, triGia, tinhThue());
    }
}
