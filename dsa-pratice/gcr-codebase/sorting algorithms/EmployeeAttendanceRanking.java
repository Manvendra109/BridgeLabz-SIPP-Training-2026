import java.util.Arrays;

public class EmployeeAttendanceRanking {
    static class Employee {
        final int employeeId;
        final int attendance;

        Employee(int employeeId, int attendance) {
            this.employeeId = employeeId;
            this.attendance = attendance;
        }
    }

    static int[] topKEmployees(int[] employeeIds, int[] attendance, int k) {
        Employee[] employees = new Employee[employeeIds.length];
        for (int i = 0; i < employeeIds.length; i++) {
            employees[i] = new Employee(employeeIds[i], attendance[i]);
        }

        Arrays.sort(employees, (a, b) -> {
            if (a.attendance != b.attendance) {
                return Integer.compare(b.attendance, a.attendance);
            }
            return Integer.compare(a.employeeId, b.employeeId);
        });

        int[] topK = new int[k];
        for (int i = 0; i < k; i++) {
            topK[i] = employees[i].employeeId;
        }
        return topK;
    }

    public static void main(String[] args) {
        int[] employeeIds = {101, 102, 103, 104, 105};
        int[] attendance = {92, 85, 98, 92, 80};
        System.out.println(Arrays.toString(topKEmployees(employeeIds, attendance, 3)));
    }
}