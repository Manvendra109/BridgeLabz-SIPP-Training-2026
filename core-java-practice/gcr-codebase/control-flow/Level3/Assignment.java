import java.util.Scanner;

public class Assignment {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Leap Year (Multiple if-else)
        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        if (year < 1582) {
            System.out.println("Valid only for year 1582 or later");
        } else if (year % 400 == 0) {
            System.out.println("Leap Year");
        } else if (year % 100 == 0) {
            System.out.println("Not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }

        // 2. Leap Year (Single if Condition)
        System.out.print("\nEnter a year: ");
        int year2 = sc.nextInt();

        if (year2 >= 1582 &&
                ((year2 % 4 == 0 && year2 % 100 != 0) ||
                 (year2 % 400 == 0))) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }

        // 3. Prime Number
        System.out.print("\nEnter a number: ");
        int primeNum = sc.nextInt();

        boolean isPrime = true;

        if (primeNum <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < primeNum; i++) {
                if (primeNum % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }

        // 4. Armstrong Number
        System.out.print("\nEnter a number: ");
        int number = sc.nextInt();

        int originalNumber = number;
        int sum = 0;

        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum += digit * digit * digit;
            originalNumber /= 10;
        }

        if (sum == number) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        // 5. Count Digits
        System.out.print("\nEnter a number: ");
        int digitNumber = sc.nextInt();

        int count = 0;
        int temp = digitNumber;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                temp /= 10;
                count++;
            }
        }

        System.out.println("Number of Digits = " + count);

        // 6. Harshad Number
        System.out.print("\nEnter a number: ");
        int harshadNum = sc.nextInt();

        int temp1 = harshadNum;
        int digitSum = 0;

        while (temp1 != 0) {
            digitSum += temp1 % 10;
            temp1 /= 10;
        }

        if (harshadNum % digitSum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }

        // 7. Abundant Number
        System.out.print("\nEnter a number: ");
        int abundantNum = sc.nextInt();

        int divisorSum = 0;

        for (int i = 1; i < abundantNum; i++) {
            if (abundantNum % i == 0) {
                divisorSum += i;
            }
        }

        if (divisorSum > abundantNum) {
            System.out.println("Abundant Number");
        } else {
            System.out.println("Not an Abundant Number");
        }

        // 8. Calculator using switch-case
        System.out.print("\nEnter first number: ");
        double first = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        String op = sc.next();

        System.out.print("Enter second number: ");
        double second = sc.nextDouble();

        switch (op) {
            case "+":
                System.out.println("Result = " + (first + second));
                break;

            case "-":
                System.out.println("Result = " + (first - second));
                break;

            case "*":
                System.out.println("Result = " + (first * second));
                break;

            case "/":
                if (second != 0) {
                    System.out.println("Result = " + (first / second));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }

        sc.close();
    }
}
