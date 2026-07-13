import java.util.Scanner;

public class PosNegEvenOddAndCompare {
    private static int isPositive(int number) {
        if (number > 0) {
            return 1;
        }
        if (number < 0) {
            return -1;
        }
        return 0;
    }

    private static boolean isEven(int number) {
        return number % 2 == 0;
    }

    private static int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        }
        if (number1 < number2) {
            return -1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.println();
        for (int number : numbers) {
            int sign = isPositive(number);
            if (sign > 0) {
                System.out.print(number + " is positive and ");
                System.out.println(isEven(number) ? "even." : "odd.");
            } else if (sign < 0) {
                System.out.println(number + " is negative.");
            } else {
                System.out.println(number + " is zero.");
            }
        }

        int comparison = compare(numbers[0], numbers[numbers.length - 1]);
        if (comparison == 0) {
            System.out.println("First and last elements are equal.");
        } else if (comparison > 0) {
            System.out.println("First element is greater than last element.");
        } else {
            System.out.println("First element is less than last element.");
        }

        scanner.close();
    }
}
