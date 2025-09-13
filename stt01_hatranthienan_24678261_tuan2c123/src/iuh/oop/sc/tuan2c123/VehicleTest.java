package iuh.oop.sc.tuan2c123;

public class VehicleTest {
	public static void main(String[] args) {
        Vehicle[] arr = new Vehicle[] {
            new Vehicle("Nguyen Thi Loan", "Future Neo", 35000000.0, 100),
            new Vehicle("Le Minh Tinh", "Ford Ranger", 250000000.0, 300),
            new Vehicle("Nguyen Minh Triet", "Landscape", 1500000.0, 150)
        };

        System.out.printf("%-20s %-15s %10s %15s %15s%n", "Chu xe","Loai xe","Dung tich","Tri gia","Thue phai nop");
        double totalTax = 0;
        for (Vehicle v : arr) {
            System.out.println(v); // toString() đã định nghĩa in chi tiết
            totalTax += v.tinhThue();
        }
        System.out.printf("Tong tien thue (tat ca xe) = %.2f%n", totalTax);
    }
}
