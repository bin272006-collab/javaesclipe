package iuh.oop.sc.tuan2c123;

public class HinhChuNhat {
	 private double chieuDai;
	    private double chieuRong;

	    // Constructor
	    public HinhChuNhat(double dai, double rong) {
	        this.chieuDai = dai > 0 ? dai : 1;
	        this.chieuRong = rong > 0 ? rong : 1;
	    }

	    // Getter & Setter
	    public double getChieuDai() { return chieuDai; }
	    public void setChieuDai(double dai) { 
	        if (dai > 0) this.chieuDai = dai; 
	    }

	    public double getChieuRong() { return chieuRong; }
	    public void setChieuRong(double rong) { 
	        if (rong > 0) this.chieuRong = rong; 
	    }

	    // Methods
	    public double dienTich() {
	        return chieuDai * chieuRong;
	    }

	    public double chuVi() {
	        return 2 * (chieuDai + chieuRong);
	    }

	    @Override
	    public String toString() {
	        return String.format("Dài: %.2f, Rộng: %.2f, CV: %.2f, DT: %.2f",
	                chieuDai, chieuRong, chuVi(), dienTich());
	    }
	}

