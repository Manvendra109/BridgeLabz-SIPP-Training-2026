import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SmartClassroomAttendanceTracker {
    private final HashMap<String, ArrayList<String>> attendanceBySubject = new HashMap<>();

    public void markAttendance(String subjectName, String studentName) {
        ArrayList<String> students = attendanceBySubject.computeIfAbsent(subjectName, key -> new ArrayList<>());

        if (students.contains(studentName)) {
            System.out.println("Duplicate attendance rejected for " + studentName + " in " + subjectName);
            return;
        }

        students.add(studentName);
        System.out.println("Attendance marked: " + studentName + " in " + subjectName);
    }

    public void displayAttendance() {
        for (Map.Entry<String, ArrayList<String>> entry : attendanceBySubject.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
            System.out.println("Total students present: " + entry.getValue().size());
        }
    }

    public static void main(String[] args) {
        SmartClassroomAttendanceTracker tracker = new SmartClassroomAttendanceTracker();

        tracker.markAttendance("Java", "Asha");
        tracker.markAttendance("Java", "Ravi");
        tracker.markAttendance("Python", "Asha");
        tracker.markAttendance("Java", "Asha");
        tracker.markAttendance("Python", "Meera");

        System.out.println();
        tracker.displayAttendance();
    }
}