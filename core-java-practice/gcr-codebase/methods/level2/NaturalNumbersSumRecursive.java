import java.util.Scanner;

public class NaturalNumbersSumRecursive {
    private static int sumRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sumRecursive(n - 1);
    }

    private static int sumByFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a natural number greater than 0.");
            scanner.close();
            return;
        }

        int recursiveSum = sumRecursive(n);
        int formulaSum = sumByFormula(n);

        System.out.println("Sum using recursion: " + recursiveSum);
        System.out.println("Sum using formula: " + formulaSum);
        System.out.println("Both results are same: " + (recursiveSum == formulaSum));

        scanner.close();
    }
}
