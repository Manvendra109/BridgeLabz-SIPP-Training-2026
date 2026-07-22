import java.util.PriorityQueue;

public class PatientTriageQueue {
    static class Patient {
        int priority;
        String name;

        Patient(int priority, String name) {
            this.priority = priority;
            this.name = name;
        }
    }

    private final PriorityQueue<Patient> triageQueue = new PriorityQueue<>((a, b) -> Integer.compare(a.priority, b.priority));

    public void admitPatient(Patient patient) {
        triageQueue.offer(patient);
    }

    public Patient callNextPatient() {
        if (triageQueue.isEmpty()) {
            throw new RuntimeException("No patients waiting");
        }

        return triageQueue.poll();
    }

    public Patient peekNextPatient() {
        if (triageQueue.isEmpty()) {
            throw new RuntimeException("No patients waiting");
        }

        return triageQueue.peek();
    }

    public boolean isEmpty() {
        return triageQueue.isEmpty();
    }

    public static void main(String[] args) {
        PatientTriageQueue triageQueue = new PatientTriageQueue();

        triageQueue.admitPatient(new Patient(3, "Asha"));
        triageQueue.admitPatient(new Patient(1, "Ravi"));
        triageQueue.admitPatient(new Patient(2, "Neha"));

        System.out.println(triageQueue.peekNextPatient().name);
        System.out.println(triageQueue.callNextPatient().name);
        System.out.println(triageQueue.callNextPatient().name);
        System.out.println(triageQueue.callNextPatient().name);
    }
}