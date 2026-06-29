import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SubsetsRecursive {
    public static void subsets(int[] arr, int idx, List<Integer> cur, List<List<Integer>> res) {
        if (idx == arr.length) {
            res.add(new ArrayList<>(cur));
            return;
        }
        // exclude
        subsets(arr, idx + 1, cur, res);
        // include
        cur.add(arr[idx]);
        subsets(arr, idx + 1, cur, res);
        cur.remove(cur.size() - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        List<List<Integer>> res = new ArrayList<>();
        subsets(arr, 0, new ArrayList<>(), res);
        for (List<Integer> subset : res) {
            for (int v : subset) System.out.print(v + " ");
            System.out.println();
        }
        sc.close();
    }
}