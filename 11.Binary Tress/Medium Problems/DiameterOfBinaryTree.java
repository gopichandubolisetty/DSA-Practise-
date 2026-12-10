public class DiameterOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int dia = 0;

    public static int find(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int lH = find(root.left);
        int rH = find(root.right);

        dia = Math.max(lH + rH, dia);

        return Math.max(lH, rH) + 1;
    }

    public static int diameterOfBinaryTree(TreeNode root) {
        dia = 0;
        find(root);
        return dia;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println(diameterOfBinaryTree(root));
    }
}