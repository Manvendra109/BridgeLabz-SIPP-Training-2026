public class EmployeeDetails {
    String name;
    int id;
    double salary;

    public EmployeeDetails(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        EmployeeDetails employee = new EmployeeDetails("Aman", 101, 45000);
        employee.displayDetails();
    }
}