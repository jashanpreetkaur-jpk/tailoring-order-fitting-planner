
import java.sql.*;
import java.util.*;
import java.util.stream.Collectors;

public class ReportManager {

    public static void pendingOrdersReport(Connection con) throws SQLException {
        List<OrderRow> pending = OrderManager.loadOrders(con).stream()
                .filter(o -> !o.status.equals(OrderManager.READY))
                .sorted(Comparator.comparing(o -> o.dueDate))
                .collect(Collectors.toList());

        System.out.println("\nPENDING ORDERS");
        if (pending.isEmpty()) {
            System.out.println("No pending orders.");
        }
        for (OrderRow o : pending) {
            System.out.printf("%d | %s | %s x%d | Due: %s | Balance: %.2f | %s%n",
                    o.id, o.customer, o.garment, o.quantity, o.dueDate, o.balance(), o.status);
        }

        Map<String, Integer> perCustomer = new HashMap<>();
        for (OrderRow o : pending) {
            perCustomer.put(o.customer, perCustomer.getOrDefault(o.customer, 0) + 1);
        }
        System.out.println("Pending orders by customer: " + perCustomer);
    }

    public static void upcomingAppointmentsReport(Connection con) throws SQLException {
        String sql = "SELECT a.appointment_id, o.order_id, c.name, t.name, a.appointment_date, a.appointment_time "
                + "FROM Appointment a "
                + "JOIN TailoringOrder o ON a.order_id=o.order_id "
                + "JOIN Customer c ON o.customer_id=c.customer_id "
                + "JOIN Tailor t ON a.tailor_id=t.tailor_id "
                + "WHERE a.appointment_date >= CURDATE() "
                + "ORDER BY a.appointment_date, a.appointment_time";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\nUPCOMING APPOINTMENTS");
            boolean any = false;
            while (rs.next()) {
                any = true;
                System.out.printf("Appt %d | Order %d | %s | Tailor: %s | %s %s%n",
                        rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4),
                        rs.getDate(5), rs.getTime(6));
            }
            if (!any) {
                System.out.println("No upcoming appointments.");
            }
        }
    }

    public static void monthlyRevenueReport(Connection con) throws SQLException {
        String sql = "SELECT YEAR(payment_date) AS yr, MONTH(payment_date) AS mn, SUM(amount) AS revenue "
                + "FROM Payment GROUP BY YEAR(payment_date), MONTH(payment_date) ORDER BY yr DESC, mn DESC";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\nMONTHLY REVENUE");
            while (rs.next()) {
                System.out.printf("%04d-%02d : Rs. %.2f%n",
                        rs.getInt("yr"), rs.getInt("mn"), rs.getDouble("revenue"));
            }
        }
    }
}
