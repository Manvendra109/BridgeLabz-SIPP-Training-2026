public class EmployeePayrollSystem {
    abstract static class Employee {
        private String employeeId;
        private String employeeName;

        Employee(String employeeId, String employeeName) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public void setEmployeeId(String employeeId) {
            this.employeeId = employeeId;
        }

        public String getEmployeeName() {
            return employeeName;
        }

        public void setEmployeeName(String employeeName) {
            this.employeeName = employeeName;
        }

        public abstract double calculateSalary();

        public void displayEmployeeInfo() {
            System.out.println("Employee ID: " + employeeId);
            System.out.println("Employee Name: " + employeeName);
        }
    }

    static class FullTimeEmployee extends Employee {
        private double monthlySalary;

        FullTimeEmployee(String employeeId, String employeeName, double monthlySalary) {
            super(employeeId, employeeName);
            this.monthlySalary = monthlySalary;
        }

        public double getMonthlySalary() {
            return monthlySalary;
        }

        public void setMonthlySalary(double monthlySalary) {
            this.monthlySalary = monthlySalary;
        }

        @Override
        public double calculateSalary() {
            return monthlySalary;
        }
    }

    static class PartTimeEmployee extends Employee {
        private double hoursWorked;
        private double hourlyRate;

        PartTimeEmployee(String employeeId, String employeeName, double hoursWorked, double hourlyRate) {
            super(employeeId, employeeName);
            this.hoursWorked = hoursWorked;
            this.hourlyRate = hourlyRate;
        }

        public double getHoursWorked() {
            return hoursWorked;
        }

        public void setHoursWorked(double hoursWorked) {
            this.hoursWorked = hoursWorked;
        }

        public double getHourlyRate() {
            return hourlyRate;
        }

        public void setHourlyRate(double hourlyRate) {
            this.hourlyRate = hourlyRate;
        }

        @Override
        public double calculateSalary() {
            return hoursWorked * hourlyRate;
        }
    }

    public static void main(String[] args) {
        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee("FT1001", "Asha", 65000);
        PartTimeEmployee partTimeEmployee = new PartTimeEmployee("PT2001", "Ravi", 85, 350);

        fullTimeEmployee.displayEmployeeInfo();
        System.out.println("Calculated Salary: " + fullTimeEmployee.calculateSalary());
        System.out.println();

        partTimeEmployee.displayEmployeeInfo();
        System.out.println("Calculated Salary: " + partTimeEmployee.calculateSalary());
    }
}