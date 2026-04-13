package Session18;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/productmanagement";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456"; // sửa theo máy bạn

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver"); // load driver
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Lỗi kết nối DB: " + e.getMessage());
            return null;
        }
    }
}