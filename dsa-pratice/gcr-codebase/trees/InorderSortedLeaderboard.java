import java.util.ArrayList;
import java.util.List;

public class InorderSortedLeaderboard {
    public static void inorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }

        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
    }

    public static List<Integer> getSortedLeaderboard(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(40,
            new TreeNode(20, new TreeNode(10), new TreeNode(30)),
            new TreeNode(60, new TreeNode(50), new TreeNode(70))
        );

        System.out.println(getSortedLeaderboard(root));
    }
}