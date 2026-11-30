
import java.sql.*;

public class CustomerManager {

    public static void addCustomer(Connection con) throws SQLException {
        System.out.print("Customer name: ");
        String name = InputHelper.sc.nextLine().trim();
        System.out.print("Phone: ");
        String phone = InputHelper.sc.nextLine().trim();
        System.out.print("Address: ");
        String address = InputHelper.sc.nextLine().trim();

        String sql = "INSERT INTO Customer(name,phone,address) VALUES(?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, address);
            ps.executeUpdate();
            System.out.println("Customer added successfully.");
        }
    }

    public static void viewCustomers(Connection con) throws SQLException {
        String sql = "SELECT customer_id,name,phone,address FROM Customer ORDER BY customer_id";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\nID | Name | Phone | Address");
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s%n",
                        rs.getInt("customer_id"), rs.getString("name"),
                        rs.getString("phone"), rs.getString("address"));
            }
        }
    }
}
