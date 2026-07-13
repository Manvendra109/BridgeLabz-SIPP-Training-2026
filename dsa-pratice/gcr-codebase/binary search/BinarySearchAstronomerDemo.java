import java.util.Arrays;

public class BinarySearchAstronomerDemo {
    static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    static int searchRotatedSortedArray(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            }

            if (arr[left] <= arr[mid]) {
                if (arr[left] <= target && target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (arr[mid] < target && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }

    static int findFirstOccurrence(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                result = mid;
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    static int findLastOccurrence(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                result = mid;
                left = mid + 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    static int findMinimum(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return arr[left];
    }

    public static void main(String[] args) {
        int[] starBrightness = {11, 18, 22, 25, 31, 40, 45, 52, 60, 68, 74, 81, 90};
        int[] rotatedCatalog = {45, 52, 60, 68, 74, 81, 90, 11, 18, 22, 25, 31, 40};
        int[] repeatedBrightness = {11, 18, 22, 25, 25, 25, 31, 40, 45};

        int target = 68;
        System.out.println("Binary search index: " + binarySearch(starBrightness, target));
        System.out.println("Rotated catalog search index: " + searchRotatedSortedArray(rotatedCatalog, 25));
        System.out.println("First occurrence of 25: " + findFirstOccurrence(repeatedBrightness, 25));
        System.out.println("Last occurrence of 25: " + findLastOccurrence(repeatedBrightness, 25));
        System.out.println("Minimum element in rotated catalog: " + findMinimum(rotatedCatalog));
        System.out.println("Sorted star brightness: " + Arrays.toString(starBrightness));
    }
}