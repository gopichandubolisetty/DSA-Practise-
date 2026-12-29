class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class FloorAndCeilInABST {

    public static int findFloor(Node root, int key) {
        int floor = -1;
        while (root != null) {
            if (root.data == key) {
                return root.data;
            }
            if (key > root.data) {
                floor = root.data;
                root = root.right;
            } else {
                root = root.left;
            }
        }
        return floor;
    }

    public static int findCeil(Node root, int key) {
        int ceil = -1;
        while (root != null) {
            if (root.data == key) {
                return root.data;
            }
            if (key < root.data) {
                ceil = root.data;
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return ceil;
    }

    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);
        root.left.left = new Node(2);
        root.left.right = new Node(6);
        root.right.left = new Node(12);
        root.right.right = new Node(18);

        int key = 11;
        System.out.println("Floor of " + key + ": " + findFloor(root, key));
        System.out.println("Ceil of " + key + ": " + findCeil(root, key));
    }
}