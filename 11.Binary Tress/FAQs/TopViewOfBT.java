import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

class Pair {
    TreeNode node;
    int hd;

    Pair(TreeNode node, int hd) {
        this.node = node;
        this.hd = hd;
    }
}

public class TopViewOfBT {
    public static List<Integer> topView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
         if(root==null){
            return result;
        }
        Queue<Pair> qu = new ArrayDeque<>();
        Map<Integer,Integer> map = new HashMap<>();
        int minHD=0;
        int maxHD=0;

        qu.offer(new Pair(root,0));
        while(!qu.isEmpty()){
            Pair current = qu.poll();
            TreeNode node = current.node;
            int ind = current.hd;
            if(!map.containsKey(ind)){
                map.put(ind,node.val);
                minHD = Math.min(minHD,ind);
                maxHD = Math.max(ind,maxHD);
            }
            if(node.left!=null){
                qu.offer(new Pair(node.left,ind-1));
            }

            if(node.right!=null){
                qu.offer(new Pair(node.right,ind+1));
            }
        }
        for(int i=minHD;i<=maxHD;i++){
            result.add(map.get(i));
        }
        return result;
    }

    public static void main(String[] args) {
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.right = new TreeNode(4);
        root1.right.right = new TreeNode(5);

        System.out.println(topView(root1));

        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);
        root2.left.left = new TreeNode(4);
        root2.left.right = new TreeNode(5);
        root2.right.left = new TreeNode(6);
        root2.right.right = new TreeNode(7);

        System.out.println(topView(root2));
    }
}