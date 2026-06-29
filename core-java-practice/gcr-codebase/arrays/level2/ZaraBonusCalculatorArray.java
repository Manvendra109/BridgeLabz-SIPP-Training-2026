import java.util.Scanner;

public class ZaraBonusCalculatorArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] salaries = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonuses = new double[10];
        double[] newSalaries = new double[10];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Employee " + (i + 1));
            System.out.print("Enter salary: ");
            double salary = scanner.nextDouble();
            System.out.print("Enter years of service: ");
            double years = scanner.nextDouble();

            if (salary <= 0 || years < 0) {
                System.out.println("Invalid input. Salary must be greater than 0 and years of service cannot be negative.");
                i--;
                System.out.println();
                continue;
            }

            salaries[i] = salary;
            yearsOfService[i] = years;
            System.out.println();
        }

        for (int i = 0; i < salaries.length; i++) {
            double bonusRate = yearsOfService[i] > 5 ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * bonusRate;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        System.out.println("Bonus details for employees:");
        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Employee " + (i + 1) + ": old salary = " + salaries[i]
                    + ", bonus = " + bonuses[i] + ", new salary = " + newSalaries[i]);
        }

        System.out.println();
        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);

        scanner.close();
    }
}
