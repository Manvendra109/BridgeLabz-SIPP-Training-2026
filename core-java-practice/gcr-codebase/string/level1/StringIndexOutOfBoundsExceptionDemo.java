import java.util.Scanner;

public class StringIndexOutOfBoundsExceptionDemo {
    private static void generateException(String text) {
        System.out.println(text.charAt(text.length()));
    }

    private static void handleException(String text) {
        try {
            System.out.println(text.charAt(text.length()));
        } catch (StringIndexOutOfBoundsException exception) {
            System.out.println("StringIndexOutOfBoundsException handled: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.next();
        scanner.close();

        try {
            generateException(text);
        } catch (StringIndexOutOfBoundsException exception) {
            System.out.println("Exception generated in generateException(): " + exception);
        }

        handleException(text);
    }
}
