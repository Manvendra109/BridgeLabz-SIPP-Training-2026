import java.util.PriorityQueue;

public class EmergencyTriageQueue {
    static class Patient {
        int severity;
        String name;

        Patient(int severity, String name) {
            this.severity = severity;
            this.name = name;
        }
    }

    private final PriorityQueue<Patient> triageQueue = new PriorityQueue<>((a, b) -> Integer.compare(b.severity, a.severity));

    public void addPatient(Patient patient) {
        triageQueue.offer(patient);
    }

    public Patient treatNext() {
        if (triageQueue.isEmpty()) {
            throw new RuntimeException("No patients waiting");
        }

        return triageQueue.poll();
    }

    public Patient peekMostSevere() {
        if (triageQueue.isEmpty()) {
            throw new RuntimeException("No patients waiting");
        }

        return triageQueue.peek();
    }

    public static void main(String[] args) {
        EmergencyTriageQueue triageQueue = new EmergencyTriageQueue();
        triageQueue.addPatient(new Patient(5, "Asha"));
        triageQueue.addPatient(new Patient(9, "Ravi"));
        triageQueue.addPatient(new Patient(7, "Neha"));

        System.out.println(triageQueue.peekMostSevere().name);
        System.out.println(triageQueue.treatNext().name);
        System.out.println(triageQueue.treatNext().name);
    }
}