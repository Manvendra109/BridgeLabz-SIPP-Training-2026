import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class MergeKSortedLogs {
    static class LogEntry {
        long timestamp;
        String message;

        LogEntry(long timestamp, String message) {
            this.timestamp = timestamp;
            this.message = message;
        }

        @Override
        public String toString() {
            return timestamp + ":" + message;
        }
    }

    public static List<LogEntry> mergeKSortedLogs(List<List<LogEntry>> sources) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Long.compare(
            sources.get(a[0]).get(a[1]).timestamp,
            sources.get(b[0]).get(b[1]).timestamp));

        for (int i = 0; i < sources.size(); i++) {
            if (!sources.get(i).isEmpty()) {
                minHeap.offer(new int[]{i, 0});
            }
        }

        List<LogEntry> merged = new ArrayList<>();

        while (!minHeap.isEmpty()) {
            int[] top = minHeap.poll();
            int sourceIdx = top[0];
            int elemIdx = top[1];
            merged.add(sources.get(sourceIdx).get(elemIdx));

            if (elemIdx + 1 < sources.get(sourceIdx).size()) {
                minHeap.offer(new int[]{sourceIdx, elemIdx + 1});
            }
        }

        return merged;
    }

    public static void main(String[] args) {
        List<List<LogEntry>> sources = new ArrayList<>();

        List<LogEntry> serverA = new ArrayList<>();
        serverA.add(new LogEntry(1, "A-start"));
        serverA.add(new LogEntry(4, "A-mid"));

        List<LogEntry> serverB = new ArrayList<>();
        serverB.add(new LogEntry(2, "B-start"));
        serverB.add(new LogEntry(5, "B-mid"));

        List<LogEntry> serverC = new ArrayList<>();
        serverC.add(new LogEntry(3, "C-start"));
        serverC.add(new LogEntry(6, "C-mid"));

        sources.add(serverA);
        sources.add(serverB);
        sources.add(serverC);

        System.out.println(mergeKSortedLogs(sources));
    }
}