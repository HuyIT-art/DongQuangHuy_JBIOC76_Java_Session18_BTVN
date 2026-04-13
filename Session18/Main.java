package Session18;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManagement pm = new ProductManagement();

        while (true) {
            System.out.println("\n===== PRODUCT =====");
            System.out.println("1. Danh sách");
            System.out.println("2. Thêm");
            System.out.println("3. Xóa");
            System.out.println("4. Tìm kiếm");
            System.out.println("5. Thống kê");
            System.out.println("0. Thoát");

            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1: pm.listProducts(); break;
                case 2:
                    System.out.print("Tên: ");
                    String name = sc.nextLine();
                    System.out.print("Giá: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Catalog: ");
                    String catalog = sc.nextLine();

                    pm.addProduct(name, price, title, catalog);
                    break;

                case 3:
                    System.out.print("ID: ");
                    pm.deleteProduct(Integer.parseInt(sc.nextLine()));
                    break;

                case 4:
                    System.out.print("Tên: ");
                    pm.searchProduct(sc.nextLine());
                    break;

                case 5:
                    pm.stats();
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}
