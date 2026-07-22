public class BSTSearch {
    public static boolean search(BSTNode root, int target) {
        BSTNode current = root;

        while (current != null) {
            if (target == current.val) {
                return true;
            }
            current = target < current.val ? current.left : current.right;
        }

        return false;
    }

    public static void main(String[] args) {
        BSTNode root = new BSTNode(50,
            new BSTNode(30, new BSTNode(20), new BSTNode(40)),
            new BSTNode(70, new BSTNode(60), new BSTNode(80))
        );

        System.out.println(search(root, 60));
        System.out.println(search(root, 90));
    }
}