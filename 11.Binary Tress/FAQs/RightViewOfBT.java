import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;

        Stack<TreeNode> nodes = new Stack<>();
        Stack<Integer> depths = new Stack<>();

        nodes.push(root);
        depths.push(1);
        int maxDepth = 0;

        while (!nodes.isEmpty()) {
            TreeNode curr = nodes.pop();
            int depth = depths.pop();

            if (depth > maxDepth) {
                ans.add(curr.val);
                maxDepth = depth;
            }

            if (curr.left != null) {
                nodes.push(curr.left);
                depths.push(depth + 1);
            }
            if (curr.right != null) {
                nodes.push(curr.right);
                depths.push(depth + 1);
            }
        }

        return ans;
    }
}

public class RightViewOfBT {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);

        Solution solution = new Solution();
        List<Integer> result = solution.rightSideView(root);

        System.out.println(result);
    }
}