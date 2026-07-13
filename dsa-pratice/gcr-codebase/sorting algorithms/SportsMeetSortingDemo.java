import java.util.Arrays;

public class SportsMeetSortingDemo {
    static class BubbleSortResult {
        int[] sorted;
        int swaps;
        boolean alreadySorted;

        BubbleSortResult(int[] sorted, int swaps, boolean alreadySorted) {
            this.sorted = sorted;
            this.swaps = swaps;
            this.alreadySorted = alreadySorted;
        }
    }

    static BubbleSortResult bubbleSort(int[] values) {
        int[] arr = Arrays.copyOf(values, values.length);
        int swaps = 0;
        boolean alreadySorted = true;

        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                    alreadySorted = false;
                }
            }
            if (!swapped) {
                break;
            }
        }

        return new BubbleSortResult(arr, swaps, alreadySorted);
    }

    static int[] insertionSort(int[] values) {
        int[] arr = Arrays.copyOf(values, values.length);

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        return arr;
    }

    static void traceBubbleSortPasses(int[] values) {
        int[] arr = Arrays.copyOf(values, values.length);
        System.out.println("Bubble Sort pass-by-pass trace:");
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            System.out.println("Pass " + (i + 1) + ": " + Arrays.toString(arr));
        }
    }

    static int[] topThreeMedalists(int[] scores) {
        int[] sorted = Arrays.copyOf(scores, scores.length);
        Arrays.sort(sorted);
        int size = Math.min(3, sorted.length);
        int[] topThree = new int[size];
        for (int i = 0; i < size; i++) {
            topThree[i] = sorted[sorted.length - 1 - i];
        }
        return topThree;
    }

    public static void main(String[] args) {
        int[] athleteScores = {64, 25, 12, 22, 11, 98, 75, 44, 56, 87, 93, 29, 61, 48, 39, 81, 70, 15, 99, 53, 67, 24, 36, 41, 88, 59, 72, 18, 90, 31, 45, 62, 77, 14, 26, 33, 49, 58, 69, 73, 84, 95, 28, 37, 46, 55, 66, 79, 82, 91};

        BubbleSortResult bubbleResult = bubbleSort(athleteScores);
        System.out.println("Bubble Sort result: " + Arrays.toString(bubbleResult.sorted));
        System.out.println("Total swaps: " + bubbleResult.swaps);
        System.out.println("Already sorted best case: " + bubbleResult.alreadySorted);

        int[] insertionSorted = insertionSort(athleteScores);
        System.out.println("Insertion Sort result: " + Arrays.toString(insertionSorted));

        System.out.println("Top 3 medalists: " + Arrays.toString(topThreeMedalists(athleteScores)));

        traceBubbleSortPasses(new int[]{64, 25, 12, 22, 11});
    }
}