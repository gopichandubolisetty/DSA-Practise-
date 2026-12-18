import java.util.Stack;
public class FlattenBinaryTreeToLinkedList {
    static class TreeNode {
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

    public static void flatten(TreeNode root) {
        // TreeNode curr = root;
        // while (curr != null) {
        //     if (curr.left != null) {
        //         TreeNode prev = curr.left;
        //         while (prev.right != null) {
        //             prev = prev.right;
        //         }
        //         prev.right = curr.right;
        //         curr.right = curr.left;
        //         curr.left = null;
        //     }
        //     curr = curr.right;
        // }

        
        if (root == null) {
            return;
        }
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            TreeNode curr = st.pop();
            if (curr.right != null) {
                st.push(curr.right);
            }
            if (curr.left != null) {
                st.push(curr.left);
            }
            if (!st.isEmpty()) {
                curr.right = st.peek();
            }
            curr.left = null;
        }
    
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(6);

        flatten(root);

        TreeNode curr = root;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.right;
        }
    }
}