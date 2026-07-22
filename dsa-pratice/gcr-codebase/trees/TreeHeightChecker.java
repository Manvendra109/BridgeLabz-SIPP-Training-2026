public class TreeHeightChecker {
    public static int height(TreeNode node) {
        if (node == null) {
            return -1;
        }

        return Math.max(height(node.left), height(node.right)) + 1;
    }

    public static boolean isTooDeep(TreeNode root, int threshold) {
        return height(root) > threshold;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), null),
            new TreeNode(3)
        );

        System.out.println(height(root));
        System.out.println(isTooDeep(root, 1));
    }
}