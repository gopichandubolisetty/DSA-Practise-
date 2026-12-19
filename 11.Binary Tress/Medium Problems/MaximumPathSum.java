public class MaximumPathSum {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    int max;

    public int maxPathSum(TreeNode root) {
        max = Integer.MIN_VALUE;
        cal(root);
        return max;
    }

    public int cal(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = Math.max(0, cal(root.left));
        int r = Math.max(0, cal(root.right));
        max = Math.max(max, root.val + l + r);
        return root.val + Math.max(l, r);
    }

    public static void main(String[] args) {
        MaximumPathSum solution = new MaximumPathSum();

        TreeNode root1 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        System.out.println(solution.maxPathSum(root1));

        TreeNode root2 = new TreeNode(
            -10,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
        System.out.println(solution.maxPathSum(root2));
    }
}