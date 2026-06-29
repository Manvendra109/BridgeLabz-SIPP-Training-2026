import java.util.Scanner;

public class StringLengthUsingCharAt {
    private static int lengthWithoutBuiltIn(String text) {
        int count = 0;
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException exception) {
                break;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.next();

        int customLength = lengthWithoutBuiltIn(text);
        int builtInLength = text.length();

        System.out.println("Length using charAt(): " + customLength);
        System.out.println("Length using length(): " + builtInLength);
        System.out.println("Both results are same: " + (customLength == builtInLength));

        scanner.close();
    }
}
