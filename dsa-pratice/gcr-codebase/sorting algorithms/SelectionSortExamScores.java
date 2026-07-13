import java.util.Arrays;

public class SelectionSortExamScores {
    static void selectionSort(int[] scores) {
        for (int i = 0; i < scores.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < scores.length; j++) {
                if (scores[j] < scores[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = scores[i];
            scores[i] = scores[minIndex];
            scores[minIndex] = temp;
        }
    }

    public static void main(String[] args) {
        int[] scores = {86, 72, 94, 65, 78, 88};
        selectionSort(scores);
        System.out.println(Arrays.toString(scores));
    }
}