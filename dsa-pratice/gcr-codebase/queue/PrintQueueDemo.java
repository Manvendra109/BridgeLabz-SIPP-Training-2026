import java.util.ArrayDeque;
import java.util.Deque;

public class PrintQueueDemo {
    private final Deque<Integer> printQueue = new ArrayDeque<>();

    public void submitJob(int jobId) {
        printQueue.addLast(jobId);
    }

    public void submitUrgentJob(int jobId) {
        printQueue.addFirst(jobId);
    }

    public int printNextJob() {
        if (printQueue.isEmpty()) {
            throw new RuntimeException("No print jobs available");
        }

        return printQueue.removeFirst();
    }

    public int peekNextJob() {
        if (printQueue.isEmpty()) {
            throw new RuntimeException("No print jobs available");
        }

        return printQueue.peekFirst();
    }

    public boolean isEmpty() {
        return printQueue.isEmpty();
    }

    public static void main(String[] args) {
        PrintQueueDemo printQueue = new PrintQueueDemo();

        printQueue.submitJob(2001);
        printQueue.submitJob(2002);
        printQueue.submitUrgentJob(9001);

        System.out.println(printQueue.peekNextJob());
        System.out.println(printQueue.printNextJob());
        System.out.println(printQueue.printNextJob());
        System.out.println(printQueue.printNextJob());
    }
}