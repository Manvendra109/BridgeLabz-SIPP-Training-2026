public class BSTInsert {
    public static BSTNode insert(BSTNode node, int id) {
        if (node == null) {
            return new BSTNode(id);
        }

        if (id < node.val) {
            node.left = insert(node.left, id);
        } else if (id > node.val) {
            node.right = insert(node.right, id);
        }

        return node;
    }

    public static void main(String[] args) {
        BSTNode root = new BSTNode(50,
            new BSTNode(30, new BSTNode(20), new BSTNode(40)),
            new BSTNode(70)
        );

        root = insert(root, 60);
        root = insert(root, 80);
        System.out.println(BSTSearch.search(root, 60));
        System.out.println(BSTSearch.search(root, 80));
    }
}