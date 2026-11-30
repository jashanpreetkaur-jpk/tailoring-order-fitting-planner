
import java.sql.*;
import java.time.LocalDate;

public class PaymentManager {

    public static void addPayment(Connection con) throws SQLException {
        int orderId = InputHelper.readInt("Order ID: ");
        double amount = InputHelper.readDouble("Payment amount: ");
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }
        System.out.print("Payment method (Cash/UPI/Card): ");
        String method = InputHelper.sc.nextLine().trim();

        String sql = "INSERT INTO Payment(order_id,amount,payment_date,payment_method) VALUES(?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ps.setDouble(2, amount);
            ps.setDate(3, Date.valueOf(LocalDate.now()));
            ps.setString(4, method);
            ps.executeUpdate();
            System.out.println("Payment recorded.");
        }
    }
}
