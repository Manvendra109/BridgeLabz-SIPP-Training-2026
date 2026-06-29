import java.util.Scanner;

public class NullPointerExceptionDemo {
    private static void generateException() {
        String text = null;
        System.out.println(text.length());
    }

    private static void handleException() {
        String text = null;
        try {
            System.out.println(text.length());
        } catch (NullPointerException exception) {
            System.out.println("NullPointerException handled: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.close();

        try {
            generateException();
        } catch (NullPointerException exception) {
            System.out.println("Exception generated in generateException(): " + exception);
        }

        handleException();
    }
}
