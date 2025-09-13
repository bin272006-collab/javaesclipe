package iuh.oop.sc.tuan2c123;

import java.text.NumberFormat;
import java.util.Locale;

public class Account {
	
	    private long soTK;
	    private String tenTK;
	    private double soTien;
	    private String trangThai;

	    private static final double LAI_SUAT = 0.035;

	    // Constructor mặc định
	    public Account() {
	        this.soTK = 999999;
	        this.tenTK = "Chưa xác định";
	        this.soTien = 50;
	        this.trangThai = "";
	    }

	    // Constructor đủ tham số
	    public Account(long soTK, String tenTK, double soTien) {
	        this.soTK = (soTK > 0) ? soTK : 999999;
	        this.tenTK = (tenTK != null && !tenTK.isEmpty()) ? tenTK : "Chưa xác định";
	        this.soTien = (soTien >= 50) ? soTien : 50;
	        this.trangThai = "";
	    }

	    public boolean napTien(double soTienNap) {
	        if (soTienNap > 0) {
	            soTien += soTienNap;
	            return true;
	        }
	        return false;
	    }

	    public boolean rutTien(double soTienRut) {
	        if (soTienRut > 0 && soTienRut <= soTien - 50) {
	            soTien -= soTienRut;
	            return true;
	        }
	        return false;
	    }

	    public boolean chuyenTien(Account accKhac, double soTienChuyen) {
	        if (rutTien(soTienChuyen)) {
	            accKhac.napTien(soTienChuyen);
	            return true;
	        }
	        return false;
	    }

	    public void daoHan() {
	        soTien += soTien * LAI_SUAT;
	    }

	    @Override
	    public String toString() {
	        Locale vn = new Locale("vi", "VN");
	        NumberFormat nf = NumberFormat.getCurrencyInstance(vn);
	        return String.format("STK: %d, Ten: %s, So du: %s",
	                soTK, tenTK, nf.format(soTien));
	    }
	
	
}
