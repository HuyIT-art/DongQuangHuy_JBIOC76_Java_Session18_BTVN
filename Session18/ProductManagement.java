package Session18;
import java.sql.*;

public class ProductManagement {

    // List
    public void listProducts() {
        try (Connection conn = DBConnection.getConnection()) {
            CallableStatement cs = conn.prepareCall("SELECT * FROM get_all_products()");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getDouble(3));
            }

        } catch (Exception e) {
            System.out.println("Lỗi list");
        }
    }

    // Add (Transaction)
    public void addProduct(String name, double price, String title, String catalog) {
        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false); // 🔥 transaction

            CallableStatement cs = conn.prepareCall("CALL add_product(?, ?, ?, CURRENT_DATE, ?)");
            cs.setString(1, name);
            cs.setDouble(2, price);
            cs.setString(3, title);
            cs.setString(4, catalog);
            cs.execute();

            conn.commit(); // commit

            System.out.println("Thêm thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi thêm!");
        }
    }

    // Delete
    public void deleteProduct(int id) {
        try (Connection conn = DBConnection.getConnection()) {

            CallableStatement cs = conn.prepareCall("CALL delete_product(?)");
            cs.setInt(1, id);
            cs.execute();

            System.out.println("Xóa thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi xóa!");
        }
    }

    // Search
    public void searchProduct(String name) {
        try (Connection conn = DBConnection.getConnection()) {

            CallableStatement cs = conn.prepareCall("SELECT * FROM search_product(?)");
            cs.setString(1, name);

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2));
            }

        } catch (Exception e) {
            System.out.println("Lỗi search!");
        }
    }

    // Stats
    public void stats() {
        try (Connection conn = DBConnection.getConnection()) {

            CallableStatement cs = conn.prepareCall("SELECT * FROM stats_by_catalog()");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getString(1) + ": " + rs.getInt(2));
            }

        } catch (Exception e) {
            System.out.println("Lỗi stats!");
        }
    }
}
