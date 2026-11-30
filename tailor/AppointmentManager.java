
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentManager {

    // Each fitting is assumed to take 30 minutes
    private static final int DURATION_MINUTES = 30;

    public static void bookAppointment(Connection con) throws SQLException {
        int orderId = InputHelper.readInt("Order ID: ");
        showTailors(con);
        int tailorId = InputHelper.readInt("Tailor ID: ");
        LocalDate date = InputHelper.readDate("Appointment date");

        System.out.print("Appointment time (HH:MM): ");
        LocalTime time;
        try {
            time = LocalTime.parse(InputHelper.sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid time. Use HH:MM.");
            return;
        }
        System.out.print("Notes: ");
        String notes = InputHelper.sc.nextLine().trim();

        if (hasOverlap(con, tailorId, date, time)) {
            System.out.println("This tailor already has a fitting within " + DURATION_MINUTES
                    + " minutes of that time. Choose another slot.");
            return;
        }

        String sql = "INSERT INTO Appointment(order_id,tailor_id,appointment_date,appointment_time,notes) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ps.setInt(2, tailorId);
            ps.setDate(3, Date.valueOf(date));
            ps.setTime(4, Time.valueOf(time));
            ps.setString(5, notes);
            ps.executeUpdate();
            System.out.println("Appointment booked successfully.");
        }
    }

    // Two fittings overlap if their start times are less than DURATION_MINUTES apart
    private static boolean hasOverlap(Connection con, int tailorId, LocalDate date, LocalTime time) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Appointment WHERE tailor_id=? AND appointment_date=? "
                + "AND ABS(TIME_TO_SEC(appointment_time) - ?) < ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tailorId);
            ps.setDate(2, Date.valueOf(date));
            ps.setInt(3, time.toSecondOfDay());
            ps.setInt(4, DURATION_MINUTES * 60);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    private static void showTailors(Connection con) throws SQLException {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT tailor_id,name FROM Tailor ORDER BY tailor_id")) {
            System.out.println("Tailors:");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + ". " + rs.getString(2));
            }
        }
    }
}
