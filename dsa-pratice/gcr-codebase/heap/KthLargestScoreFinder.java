import java.util.PriorityQueue;

public class KthLargestScoreFinder {
    public static int findKthLargest(int[] scores, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int score : scores) {
            if (minHeap.size() < k) {
                minHeap.offer(score);
            } else if (score > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(score);
            }
        }

        if (minHeap.isEmpty()) {
            throw new IllegalArgumentException("k out of range");
        }

        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] scores = {81, 94, 67, 99, 72, 88, 76};
        System.out.println(findKthLargest(scores, 3));
    }
}