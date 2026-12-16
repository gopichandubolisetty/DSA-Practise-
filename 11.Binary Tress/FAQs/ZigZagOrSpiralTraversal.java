import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ZigZagOrSpiralTraversal {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> re = new ArrayList<>();
        if (root == null) {
            return re;
        }

        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        boolean lR = true;

        while (!q.isEmpty()) {
            int size = q.size();
            LinkedList<Integer> cL = new LinkedList<>();

            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                if (lR) {
                    cL.addLast(curr.val);
                } else {
                    cL.addFirst(curr.val);
                }

                if (curr.left != null) {
                    q.offer(curr.left);
                }
                if (curr.right != null) {
                    q.offer(curr.right);
                }
            }
            re.add(cL);
            lR = !lR;
        }
        return re;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(zigzagLevelOrder(root));
    }
}