package tree;

/**
 * Binary Search Tree: insert, search, delete, inorder/preorder/postorder traversal.
 * No use of Java's TreeMap or TreeSet.
 */
public class BinarySearchTree {
    private TreeNode root;

    private static class TreeNode {
        int key;
        TreeNode left, right;

        TreeNode(int key) {
            this.key = key;
            left = right = null;
        }
    }

    public BinarySearchTree() {
        root = null;
    }

    /** Insert a key; duplicates are not inserted. */
    public void insert(int key) {
        root = insertRec(root, key);
    }

    private TreeNode insertRec(TreeNode node, int key) {
        if (node == null) return new TreeNode(key);
        if (key < node.key) {
            node.left = insertRec(node.left, key);
        } else if (key > node.key) {
            node.right = insertRec(node.right, key);
        }
        return node;
    }

    /** Search for key. Returns true if found. */
    public boolean search(int key) {
        return searchRec(root, key);
    }

    private boolean searchRec(TreeNode node, int key) {
        if (node == null) return false;
        if (key == node.key) return true;
        return key < node.key ? searchRec(node.left, key) : searchRec(node.right, key);
    }

    /** Delete node with given key. */
    public void delete(int key) {
        root = deleteRec(root, key);
    }

    private TreeNode deleteRec(TreeNode node, int key) {
        if (node == null) return null;
        if (key < node.key) {
            node.left = deleteRec(node.left, key);
            return node;
        }
        if (key > node.key) {
            node.right = deleteRec(node.right, key);
            return node;
        }
        // key == node.key
        if (node.left == null) return node.right;
        if (node.right == null) return node.left;
        // two children: replace with inorder successor (min of right subtree)
        node.key = minValue(node.right);
        node.right = deleteRec(node.right, node.key);
        return node;
    }

    private int minValue(TreeNode node) {
        while (node.left != null) node = node.left;
        return node.key;
    }

    /** Inorder traversal (left, root, right) - returns sorted order for BST. */
    public String inorder() {
        StringBuilder sb = new StringBuilder();
        inorderRec(root, sb);
        return sb.toString().trim();
    }

    private void inorderRec(TreeNode node, StringBuilder sb) {
        if (node == null) return;
        inorderRec(node.left, sb);
        sb.append(node.key).append(" ");
        inorderRec(node.right, sb);
    }

    /** Preorder traversal (root, left, right). */
    public String preorder() {
        StringBuilder sb = new StringBuilder();
        preorderRec(root, sb);
        return sb.toString().trim();
    }

    private void preorderRec(TreeNode node, StringBuilder sb) {
        if (node == null) return;
        sb.append(node.key).append(" ");
        preorderRec(node.left, sb);
        preorderRec(node.right, sb);
    }

    /** Postorder traversal (left, right, root). */
    public String postorder() {
        StringBuilder sb = new StringBuilder();
        postorderRec(root, sb);
        return sb.toString().trim();
    }

    private void postorderRec(TreeNode node, StringBuilder sb) {
        if (node == null) return;
        postorderRec(node.left, sb);
        postorderRec(node.right, sb);
        sb.append(node.key).append(" ");
    }
}
