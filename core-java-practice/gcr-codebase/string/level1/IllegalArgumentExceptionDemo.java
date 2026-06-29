import java.util.Scanner;

public class IllegalArgumentExceptionDemo {
    private static void generateException(String text) {
        int start = 5;
        int end = 2;
        if (start > end) {
            throw new IllegalArgumentException("Start index cannot be greater than end index.");
        }
        System.out.println(text.substring(start, end));
    }

    private static void handleException(String text) {
        int start = 5;
        int end = 2;
        try {
            if (start > end) {
                throw new IllegalArgumentException("Start index cannot be greater than end index.");
            }
            System.out.println(text.substring(start, end));
        } catch (IllegalArgumentException exception) {
            System.out.println("IllegalArgumentException handled: " + exception.getMessage());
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
