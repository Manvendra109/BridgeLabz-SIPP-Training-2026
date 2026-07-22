public class BSTLowestCommonAncestor {
    public static BSTNode lowestCommonAncestor(BSTNode root, int p, int q) {
        BSTNode current = root;

        while (current != null) {
            if (p < current.val && q < current.val) {
                current = current.left;
            } else if (p > current.val && q > current.val) {
                current = current.right;
            } else {
                return current;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        BSTNode root = new BSTNode(50,
            new BSTNode(30, new BSTNode(20), new BSTNode(40)),
            new BSTNode(70, new BSTNode(60), new BSTNode(80))
        );

        BSTNode lca = lowestCommonAncestor(root, 20, 40);
        System.out.println(lca != null ? lca.val : "null");
    }
}