public class PostorderFolderDeletion {
    public static void deleteFolderTree(TreeNode node) {
        if (node == null) {
            return;
        }

        deleteFolderTree(node.left);
        deleteFolderTree(node.right);
        deleteNode(node);
    }

    private static void deleteNode(TreeNode node) {
        System.out.println("Deleting folder node: " + node.val);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), new TreeNode(5)),
            new TreeNode(3)
        );

        deleteFolderTree(root);
    }
}