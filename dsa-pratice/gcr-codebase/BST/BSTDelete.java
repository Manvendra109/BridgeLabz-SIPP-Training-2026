public class BSTDelete {
    public static BSTNode delete(BSTNode node, int sku) {
        if (node == null) {
            return null;
        }

        if (sku < node.val) {
            node.left = delete(node.left, sku);
        } else if (sku > node.val) {
            node.right = delete(node.right, sku);
        } else {
            if (node.left == null && node.right == null) {
                return null;
            }

            if (node.left == null) {
                return node.right;
            }

            if (node.right == null) {
                return node.left;
            }

            BSTNode successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }

            node.val = successor.val;
            node.right = delete(node.right, successor.val);
        }

        return node;
    }

    public static void main(String[] args) {
        BSTNode root = new BSTNode(50,
            new BSTNode(30, new BSTNode(20), new BSTNode(40)),
            new BSTNode(70, new BSTNode(60), new BSTNode(80))
        );

        root = delete(root, 70);
        System.out.println(BSTSearch.search(root, 70));
        System.out.println(BSTSearch.search(root, 60));
    }
}