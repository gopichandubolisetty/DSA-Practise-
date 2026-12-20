import java.util.ArrayDeque;
import java.util.Queue;

public class MaximumWidthOfBT {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static class Pair {
        TreeNode node;
        int index;

        Pair(TreeNode node, int index) {
            this.node = node;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Queue<Pair> qu = new ArrayDeque<>();
        qu.offer(new Pair(root, 0));
        int width = 0;

        while (!qu.isEmpty()) {
            int first = 0;
            int last = 0;
            int size = qu.size();
            int mi = qu.peek().index;

            for (int i = 0; i < size; i++) {
                Pair current = qu.poll();
                int cuI = current.index - mi;

                if (current.node.left != null) {
                    qu.offer(new Pair(current.node.left, 2 * cuI));
                }
                if (current.node.right != null) {
                    qu.offer(new Pair(current.node.right, 2 * cuI + 1));
                }
                if (i == 0) {
                    first = cuI;
                }
                if (i == size - 1) {
                    last = cuI;
                }
            }

            width = Math.max(width, last - first + 1);
        }

        return width;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(3);
        root.right = new TreeNode(2);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(3);
        root.right.right = new TreeNode(9);

        MaximumWidthOfBT obj = new MaximumWidthOfBT();
        System.out.println(obj.widthOfBinaryTree(root));
    }
}