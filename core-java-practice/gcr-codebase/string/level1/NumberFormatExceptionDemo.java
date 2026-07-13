import java.util.Scanner;

public class NumberFormatExceptionDemo {
    private static void generateException(String text) {
        int number = Integer.parseInt(text);
        System.out.println("Parsed number: " + number);
    }

    private static void handleException(String text) {
        try {
            int number = Integer.parseInt(text);
            System.out.println("Parsed number: " + number);
        } catch (NumberFormatException exception) {
            System.out.println("NumberFormatException handled: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.out.println("RuntimeException handled: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.next();
        scanner.close();

        try {
            generateException(text);
        } catch (RuntimeException exception) {
            System.out.println("Exception generated in generateException(): " + exception);
        }

        handleException(text);
    }
}
