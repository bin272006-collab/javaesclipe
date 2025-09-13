package iuh.oop.sc.tuan2c123;

public class AccountTest {

	public static void main(String[] args) {
		Account a1 = new Account(111111L, "Nguyen A", 1000.0);
        Account a2 = new Account(222222L, "Le B", 500.0);

        System.out.println("=== Ban dau ===");
        System.out.println(a1);
        System.out.println(a2);

        System.out.println("\nNap tien 200 vao a1: " + (a1.napTien(200) ? "OK" : "Fail"));
        System.out.println(a1);

        System.out.println("\nRut tien 100 tu a1: " + (a1.rutTien(100) ? "OK" : "Fail"));
        System.out.println(a1);

        System.out.println("\nChuyen 300 tu a1 -> a2: " + (a1.chuyenTien(a2, 300) ? "OK" : "Fail"));
        System.out.println(a1);
        System.out.println(a2);

        a1.daoHan(); // cộng lãi
        System.out.println("\nSau dao han (a1):");
        System.out.println(a1);
    }

	

}
