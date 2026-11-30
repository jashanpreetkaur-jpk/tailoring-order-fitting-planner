
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderManager {

    public static final String[] STATUSES = {
        "Measurements Taken", "Cutting", "Stitching", "Fitting", "Ready for Delivery"
    };
    public static final String READY = "Ready for Delivery";

    // Garment categories with the stitching rate per piece
    public static final Map<String, Double> RATES = new LinkedHashMap<>();
    static {
        RATES.put("Shirt", 800.0);
        RATES.put("Trouser", 600.0);
        RATES.put("Kurta", 900.0);
        RATES.put("Blouse", 500.0);
        RATES.put("Suit", 3500.0);
    }

    public static void createOrder(Connection con) throws SQLException {
        int customerId = InputHelper.readInt("Customer ID: ");

        System.out.println("Garment categories:");
        List<String> garments = new ArrayList<>(RATES.keySet());
        for (int i = 0; i < garments.size(); i++) {
            System.out.println((i + 1) + ". " + garments.get(i) + " (Rs. " + RATES.get(garments.get(i)) + ")");
        }
        int pick = InputHelper.readInt("Choose garment number: ");
        if (pick < 1 || pick > garments.size()) {
            System.out.println("Invalid garment.");
            return;
        }
        String garment = garments.get(pick - 1);

        int quantity = InputHelper.readInt("Quantity: ");
        if (quantity < 1) {
            System.out.println("Quantity must be at least 1.");
            return;
        }
        System.out.print("Required alterations (leave blank if none): ");
        String alterations = InputHelper.sc.nextLine().trim();
        double alterationCharge = InputHelper.readDouble("Alteration charge (0 if none): ");

        LocalDate orderDate = LocalDate.now();
        LocalDate dueDate = InputHelper.readDate("Expected delivery date");
        if (dueDate.isBefore(orderDate)) {
            System.out.println("Delivery date cannot be in the past.");
            return;
        }

        double total = RATES.get(garment) * quantity + alterationCharge;
        System.out.println("Total charges = " + RATES.get(garment) + " x " + quantity
                + " + " + alterationCharge + " = Rs. " + total);

        String sql = "INSERT INTO TailoringOrder(customer_id,garment,quantity,alterations,order_date,due_date,total_amount,status) VALUES(?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, customerId);
            ps.setString(2, garment);
            ps.setInt(3, quantity);
            ps.setString(4, alterations);
            ps.setDate(5, Date.valueOf(orderDate));
            ps.setDate(6, Date.valueOf(dueDate));
            ps.setDouble(7, total);
            ps.setString(8, STATUSES[0]);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int orderId = keys.getInt(1);
                    addHistory(con, orderId, STATUSES[0]);
                    System.out.println("Order created. Order ID: " + orderId);
                }
            }
        }
    }

    public static List<OrderRow> loadOrders(Connection con) throws SQLException {
        List<OrderRow> orders = new ArrayList<>();
        String sql = "SELECT o.order_id, c.name, o.garment, o.quantity, o.due_date, o.total_amount, "
                + "(SELECT COALESCE(SUM(p.amount),0) FROM Payment p WHERE p.order_id=o.order_id), o.status "
                + "FROM TailoringOrder o JOIN Customer c ON o.customer_id=c.customer_id";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                orders.add(new OrderRow(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4),
                        rs.getDate(5).toLocalDate(), rs.getDouble(6), rs.getDouble(7), rs.getString(8)));
            }
        }
        return orders;
    }

    public static void viewOrders(Connection con) throws SQLException {
        List<OrderRow> orders = loadOrders(con);
        orders.sort(Comparator.comparing(o -> o.dueDate));
        System.out.println("\nID | Customer | Garment | Qty | Due | Total | Paid | Balance | Status");
        for (OrderRow o : orders) {
            System.out.printf("%d | %s | %s | %d | %s | %.2f | %.2f | %.2f | %s%n",
                    o.id, o.customer, o.garment, o.quantity, o.dueDate,
                    o.amount, o.paid, o.balance(), o.status);
        }
    }

    public static void updateStatus(Connection con) throws SQLException {
        int orderId = InputHelper.readInt("Order ID: ");
        System.out.println("Choose status:");
        for (int i = 0; i < STATUSES.length; i++) {
            System.out.println((i + 1) + ". " + STATUSES[i]);
        }
        int choice = InputHelper.readInt("Status number: ");
        if (choice < 1 || choice > STATUSES.length) {
            System.out.println("Invalid status.");
            return;
        }
        String status = STATUSES[choice - 1];

        try (PreparedStatement ps = con.prepareStatement("UPDATE TailoringOrder SET status=? WHERE order_id=?")) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            if (ps.executeUpdate() == 0) {
                System.out.println("Order not found.");
                return;
            }
        }
        addHistory(con, orderId, status);
        System.out.println("Order status updated to " + status + ".");
    }

    private static void addHistory(Connection con, int orderId, String status) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO OrderStatusHistory(order_id,status) VALUES(?,?)")) {
            ps.setInt(1, orderId);
            ps.setString(2, status);
            ps.executeUpdate();
        }
    }
}
