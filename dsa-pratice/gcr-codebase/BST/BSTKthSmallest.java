import java.util.ArrayDeque;
import java.util.Deque;

public class BSTKthSmallest {
    public static int kthSmallest(BSTNode root, int k) {
        Deque<BSTNode> stack = new ArrayDeque<>();
        BSTNode current = root;
        int count = 0;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            count++;
            if (count == k) {
                return current.val;
            }

            current = current.right;
        }

        throw new IllegalArgumentException("k out of range");
    }

    public static void main(String[] args) {
        BSTNode root = new BSTNode(50,
            new BSTNode(30, new BSTNode(20), new BSTNode(40)),
            new BSTNode(70, new BSTNode(60), new BSTNode(80))
        );

        System.out.println(kthSmallest(root, 3));
    }
}