import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {
    public static int[] maxThroughputWindow(int[] readings, int k) {
        if (k <= 0) {
            throw new IllegalArgumentException("k must be positive");
        }
        if (readings.length < k) {
            return new int[0];
        }

        int n = readings.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            while (!deque.isEmpty() && readings[deque.peekLast()] <= readings[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = readings[deque.peekFirst()];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] readings = {10, 6, 9, 4, 12, 8, 7, 15};
        System.out.println(Arrays.toString(maxThroughputWindow(readings, 3)));
    }
}