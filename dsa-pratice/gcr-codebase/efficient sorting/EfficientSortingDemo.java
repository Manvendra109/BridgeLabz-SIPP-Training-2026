import java.util.Arrays;
import java.util.Random;

public class EfficientSortingDemo {
    static void mergeSort(int[] arr) {
        if (arr.length < 2) {
            return;
        }
        mergeSort(arr, 0, arr.length - 1);
    }

    static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        System.arraycopy(temp, 0, arr, left, temp.length);
    }

    static void quickSortLomuto(int[] arr) {
        quickSortLomuto(arr, 0, arr.length - 1);
    }

    static void quickSortLomuto(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSortLomuto(arr, low, pivotIndex - 1);
            quickSortLomuto(arr, pivotIndex + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    static int[] countingSortGenreCodes(int[] codes) {
        int[] count = new int[21];
        for (int code : codes) {
            if (code < 1 || code > 20) {
                throw new IllegalArgumentException("Genre codes must be in the range 1 to 20");
            }
            count[code]++;
        }

        int[] sorted = new int[codes.length];
        int index = 0;
        for (int code = 1; code <= 20; code++) {
            while (count[code]-- > 0) {
                sorted[index++] = code;
            }
        }
        return sorted;
    }

    static int[] randomData(int size, int seed) {
        Random random = new Random(seed);
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(20) + 1;
        }
        return data;
    }

    static long timeMergeSort(int[] data) {
        int[] copy = Arrays.copyOf(data, data.length);
        long start = System.nanoTime();
        mergeSort(copy);
        return System.nanoTime() - start;
    }

    static long timeQuickSort(int[] data) {
        int[] copy = Arrays.copyOf(data, data.length);
        long start = System.nanoTime();
        quickSortLomuto(copy);
        return System.nanoTime() - start;
    }

    static long timeCountingSort(int[] data) {
        int[] copy = Arrays.copyOf(data, data.length);
        long start = System.nanoTime();
        countingSortGenreCodes(copy);
        return System.nanoTime() - start;
    }

    static void compareRuntime(int size) {
        int[] data = randomData(size, 100 + size);
        long mergeTime = timeMergeSort(data);
        long quickTime = timeQuickSort(data);
        long countingTime = timeCountingSort(data);

        System.out.println("Size " + size + " -> MergeSort: " + mergeTime + " ns, QuickSort: " + quickTime + " ns, CountingSort: " + countingTime + " ns");
    }

    public static void main(String[] args) {
        int[] booksByYear = {2012, 1998, 2005, 1987, 2020, 2018, 1992, 2001};
        int[] ticketPrices = {4500, 2200, 3800, 1800, 5200};
        int[] genreCodes = {7, 1, 20, 5, 7, 3, 12, 1, 18};

        int[] mergeDemo = Arrays.copyOf(booksByYear, booksByYear.length);
        mergeSort(mergeDemo);
        System.out.println("Merge Sort demo: " + Arrays.toString(mergeDemo));

        int[] quickDemo = Arrays.copyOf(ticketPrices, ticketPrices.length);
        quickSortLomuto(quickDemo);
        System.out.println("Quick Sort demo: " + Arrays.toString(quickDemo));

        System.out.println("Counting Sort demo: " + Arrays.toString(countingSortGenreCodes(genreCodes)));

        compareRuntime(100);
        compareRuntime(1000);
        compareRuntime(10000);
    }
}