public class CheckForSymmetricBTS {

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

    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode t1, TreeNode t2) {
        if (t1 == null && t2 == null) {
            return true;
        }
        if (t1 == null || t2 == null || t1.val != t2.val) {
            return false;
        }
        return isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left);
    }

    public static void main(String[] args) {
        CheckForSymmetricBTS solution = new CheckForSymmetricBTS();

        TreeNode root1 = new TreeNode(1,
                new TreeNode(2, new TreeNode(3), new TreeNode(4)),
                new TreeNode(2, new TreeNode(4), new TreeNode(3)));
        System.out.println(solution.isSymmetric(root1));

        TreeNode root2 = new TreeNode(1,
                new TreeNode(2, null, new TreeNode(3)),
                new TreeNode(2, null, new TreeNode(3)));
        System.out.println(solution.isSymmetric(root2));
    }
}





// public boolean isSymmetric(TreeNode root) {
//         if (root == null) {
//             return true;
//         }

//         Queue<TreeNode> queue = new LinkedList<>();
//         queue.offer(root.left);
//         queue.offer(root.right);

//         while (!queue.isEmpty()) {
//             TreeNode t1 = queue.poll();
//             TreeNode t2 = queue.poll();

//             if (t1 == null && t2 == null) {
//                 continue;
//             }
//             if (t1 == null || t2 == null || t1.val != t2.val) {
//                 return false;
//             }

//             queue.offer(t1.left);
//             queue.offer(t2.right);
//             queue.offer(t1.right);
//             queue.offer(t2.left);
//         }

//         return true;
//     }