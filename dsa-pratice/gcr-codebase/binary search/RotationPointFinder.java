public class RotationPointFinder {
    static int findRotationPointIndex(int[] arr) {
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

        return left;
    }

    static int findRotationPointValue(int[] arr) {
        return arr[findRotationPointIndex(arr)];
    }

    public static void main(String[] args) {
        int[] arr = {45, 52, 60, 68, 74, 81, 90, 11, 18, 22, 25, 31, 40};
        System.out.println("Rotation point index: " + findRotationPointIndex(arr));
        System.out.println("Rotation point value: " + findRotationPointValue(arr));
    }
}