import java.util.Arrays;

public class BubbleSortStudentMarks {
    static void bubbleSort(int[] marks) {
        for (int i = 0; i < marks.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < marks.length - 1 - i; j++) {
                if (marks[j] > marks[j + 1]) {
                    int temp = marks[j];
                    marks[j] = marks[j + 1];
                    marks[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] marks = {78, 56, 91, 64, 89, 72};
        bubbleSort(marks);
        System.out.println(Arrays.toString(marks));
    }
}