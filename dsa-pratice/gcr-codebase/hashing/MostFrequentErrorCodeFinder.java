import java.util.HashMap;
import java.util.Map;

public class MostFrequentErrorCodeFinder {
    public static int mostFrequentErrorCode(int[] codes) {
        if (codes == null || codes.length == 0) {
            throw new IllegalArgumentException("codes must not be empty");
        }

        Map<Integer, Integer> freq = new HashMap<>();
        int bestCode = codes[0];
        int bestCount = 0;

        for (int code : codes) {
            int count = freq.merge(code, 1, Integer::sum);
            if (count > bestCount) {
                bestCount = count;
                bestCode = code;
            }
        }

        return bestCode;
    }

    public static void main(String[] args) {
        int[] codes = {500, 404, 500, 503, 404, 500, 500};
        System.out.println(mostFrequentErrorCode(codes));
    }
}