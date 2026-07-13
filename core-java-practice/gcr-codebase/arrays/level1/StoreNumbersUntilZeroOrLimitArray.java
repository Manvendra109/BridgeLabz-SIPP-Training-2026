import java.util.Scanner;

public class StoreNumbersUntilZeroOrLimitArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        while (true) {
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double number = scanner.nextDouble();

            if (number <= 0) {
                break;
            }

            if (index == numbers.length) {
                break;
            }

            numbers[index] = number;
            index++;
        }

        System.out.print("Numbers entered: ");
        for (int i = 0; i < index; i++) {
            System.out.print(numbers[i]);
            if (i < index - 1) {
                System.out.print(", ");
            }
            total += numbers[i];
        }
        System.out.println();
        System.out.println("Sum of numbers: " + total);

        scanner.close();
    }
}
