public class BSTValidator {
    public static boolean isValidBST(BSTNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(BSTNode node, long min, long max) {
        if (node == null) {
            return true;
        }

        if (node.val <= min || node.val >= max) {
            return false;
        }

        return validate(node.left, min, node.val) && validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
        BSTNode valid = new BSTNode(10, new BSTNode(5), new BSTNode(15));
        BSTNode invalid = new BSTNode(10, new BSTNode(5, null, new BSTNode(12)), new BSTNode(15));

        System.out.println(isValidBST(valid));
        System.out.println(isValidBST(invalid));
    }
}