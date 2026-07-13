import java.util.Scanner;

public class NumberCheckerPerfectAbundantDeficientStrong {
    public static int sumOfProperDivisors(int number) {
        if (number <= 1) {
            return 0;
        }

        int sum = 1;
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                sum += i;
                int pair = number / i;
                if (pair != i) {
                    sum += pair;
                }
            }
        }
        return sum;
    }

    public static boolean isPerfect(int number) {
        return number > 0 && sumOfProperDivisors(number) == number;
    }

    public static boolean isAbundant(int number) {
        return number > 0 && sumOfProperDivisors(number) > number;
    }

    public static boolean isDeficient(int number) {
        return number > 0 && sumOfProperDivisors(number) < number;
    }

    public static boolean isStrong(int number) {
        int original = number;
        int sum = 0;
        if (number == 0) {
            return true;
        }
        number = Math.abs(number);
        while (number != 0) {
            int digit = number % 10;
            sum += factorial(digit);
            number /= 10;
        }
        return sum == Math.abs(original);
    }

    private static int factorial(int digit) {
        int result = 1;
        for (int i = 2; i <= digit; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        System.out.println("Perfect number: " + isPerfect(number));
        System.out.println("Abundant number: " + isAbundant(number));
        System.out.println("Deficient number: " + isDeficient(number));
        System.out.println("Strong number: " + isStrong(number));

        scanner.close();
    }
}
