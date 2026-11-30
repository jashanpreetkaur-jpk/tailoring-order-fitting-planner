
import java.time.LocalDate;
import java.util.Scanner;

public class InputHelper {
    public static final Scanner sc = new Scanner(System.in);

    public static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Enter a valid amount/measurement.");
            }
        }
    }

    public static LocalDate readDate(String label) {
        while (true) {
            try {
                System.out.print(label + " (YYYY-MM-DD): ");
                return LocalDate.parse(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Use date format YYYY-MM-DD.");
            }
        }
    }
}
