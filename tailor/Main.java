
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {
            System.out.println("\n===== TAILORING ORDER AND FITTING PLANNER =====");
            boolean running = true;
            while (running) {
                printMenu();
                int choice = InputHelper.readInt("Enter choice: ");
                try {
                    switch (choice) {
                        case 0 -> { System.out.println("Thank you!"); running = false; }
                        case 1 -> CustomerManager.addCustomer(con);
                        case 2 -> CustomerManager.viewCustomers(con);
                        case 3 -> MeasurementManager.saveMeasurement(con);
                        case 4 -> OrderManager.createOrder(con);
                        case 5 -> OrderManager.viewOrders(con);
                        case 6 -> OrderManager.updateStatus(con);
                        case 7 -> AppointmentManager.bookAppointment(con);
                        case 8 -> PaymentManager.addPayment(con);
                        case 9 -> ReportManager.pendingOrdersReport(con);
                        case 10 -> ReportManager.upcomingAppointmentsReport(con);
                        case 11 -> ReportManager.monthlyRevenueReport(con);
                        default -> System.out.println("Invalid choice.");
                    }
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not connect to MySQL: " + e.getMessage());
            System.out.println("Check DBConnection.java password and run schema.sql first.");
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Add Customer");
        System.out.println("2. View Customers");
        System.out.println("3. Add/Update Measurements");
        System.out.println("4. Create Tailoring Order");
        System.out.println("5. View Orders");
        System.out.println("6. Update Order Status");
        System.out.println("7. Book Fitting Appointment");
        System.out.println("8. Add Payment");
        System.out.println("9. Pending Orders Report");
        System.out.println("10. Upcoming Appointments Report");
        System.out.println("11. Monthly Revenue Report");
        System.out.println("0. Exit");
    }
}
