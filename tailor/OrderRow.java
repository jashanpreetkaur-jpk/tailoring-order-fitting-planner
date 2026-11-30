
import java.time.LocalDate;

public class OrderRow {
    int id;
    String customer;
    String garment;
    int quantity;
    LocalDate dueDate;
    double amount;
    double paid;
    String status;

    OrderRow(int id, String customer, String garment, int quantity,
             LocalDate dueDate, double amount, double paid, String status) {
        this.id = id;
        this.customer = customer;
        this.garment = garment;
        this.quantity = quantity;
        this.dueDate = dueDate;
        this.amount = amount;
        this.paid = paid;
        this.status = status;
    }

    double balance() {
        return amount - paid;
    }
}
