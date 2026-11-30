
import java.sql.*;

public class MeasurementManager {

    public static void saveMeasurement(Connection con) throws SQLException {
        int customerId = InputHelper.readInt("Customer ID: ");
        System.out.println("Enter measurements in inches (0 if not available).");
        double chest = InputHelper.readDouble("Chest: ");
        double waist = InputHelper.readDouble("Waist: ");
        double hip = InputHelper.readDouble("Hip: ");
        double shoulder = InputHelper.readDouble("Shoulder: ");
        double sleeve = InputHelper.readDouble("Sleeve: ");
        double length = InputHelper.readDouble("Length: ");
        System.out.print("Notes: ");
        String notes = InputHelper.sc.nextLine().trim();

        if (exists(con, customerId)) {
            String sql = "UPDATE Measurement SET chest=?,waist=?,hip=?,shoulder=?,sleeve=?,length=?,notes=? WHERE customer_id=?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setDouble(1, chest);
                ps.setDouble(2, waist);
                ps.setDouble(3, hip);
                ps.setDouble(4, shoulder);
                ps.setDouble(5, sleeve);
                ps.setDouble(6, length);
                ps.setString(7, notes);
                ps.setInt(8, customerId);
                ps.executeUpdate();
                System.out.println("Measurements updated.");
            }
        } else {
            String sql = "INSERT INTO Measurement(customer_id,chest,waist,hip,shoulder,sleeve,length,notes) VALUES(?,?,?,?,?,?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, customerId);
                ps.setDouble(2, chest);
                ps.setDouble(3, waist);
                ps.setDouble(4, hip);
                ps.setDouble(5, shoulder);
                ps.setDouble(6, sleeve);
                ps.setDouble(7, length);
                ps.setString(8, notes);
                ps.executeUpdate();
                System.out.println("Measurements saved.");
            }
        }
    }

    private static boolean exists(Connection con, int customerId) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("SELECT 1 FROM Measurement WHERE customer_id=?")) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
