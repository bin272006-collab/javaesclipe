package iuh.oop.sc.tuan2c123;

public class SinhVienTest {

	public static void main(String[] args) {
		 SinhVien[] ds = new SinhVien[] {
		            new SinhVien(11111, "Nguyen Thanh An", 6.50f, 8.50f),
		            new SinhVien(22222, "Le Thi Bong", 7.50f, 8.00f),
		            new SinhVien(33333, "Nguyen Hoang Anh", 5.00f, 9.00f)
		        };

		        System.out.printf("%-10s %-30s %6s %6s %6s%n", "masv","hoten","diemLT","diemTH","diemTB");
		        for (SinhVien sv : ds) {
		            System.out.println(sv); // dùng toString() trong lớp SinhVien
		        }

		        // Thử cập nhật điểm và in lại
		        ds[0].setDiemLT(7.0f);
		        System.out.println("\nSau khi cập nhật điểm LT của SV đầu:");
		        System.out.println(ds[0]);
		    }

	

}
