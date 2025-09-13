package iuh.oop.sc.tuan2c123;

public class HinhChuNhatTest {

	public static void main(String[] args) {
		 HinhChuNhat r1 = new HinhChuNhat(5, 3);
	        HinhChuNhat r2 = new HinhChuNhat(-1, 4); // constructor xử lý giá trị <=0 (ví dụ trên)
	        HinhChuNhat r3 = new HinhChuNhat(2.5, 4.0);

	        System.out.println("=== HinhChuNhat Test ===");
	        System.out.println("r1: " + r1); // toString()
	        System.out.println("r2: " + r2);
	        System.out.println("r3: " + r3);

	        System.out.printf("r1 dien tich = %.2f, chu vi = %.2f%n", r1.dienTich(), r1.chuVi());

	        // Thử thay đổi bằng setter
	        r3.setChieuDai(10);
	        r3.setChieuRong(1.5);
	        System.out.println("r3 sau khi set: " + r3);

	}

}
