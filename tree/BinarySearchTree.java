package anaslib.tree;

import anaslib.queue.AnasQueue;

public class BinarySearchTree<T extends Comparable<T>> {

    private static class TreeNode<T> {
        private T key;
        private TreeNode<T> left;
        private TreeNode<T> right;

        private TreeNode(T key) {
            this.key = key;
        }
    }

    private TreeNode<T> root;
    private int count;

    public BinarySearchTree() {
        this.root = null;
        this.count = 0;
    }

    public boolean insert(T key) {
        if (key == null) {
            throw new IllegalArgumentException("BST does not accept null keys");
        }
        if (root == null) {
            root = new TreeNode<>(key);
            count++;
            return true;
        }
        TreeNode<T> cur = root;
        while (true) {
            int cmp = key.compareTo(cur.key);
            if (cmp == 0) {
                return false;
            } else if (cmp < 0) {
                if (cur.left == null) {
                    cur.left = new TreeNode<>(key);
                    count++;
                    return true;
                }
                cur = cur.left;
            } else {
                if (cur.right == null) {
                    cur.right = new TreeNode<>(key);
                    count++;
                    return true;
                }
                cur = cur.right;
            }
        }
    }

    public boolean contains(T key) {
        if (key == null) {
            return false;
        }
        TreeNode<T> cur = root;
        while (cur != null) {
            int cmp = key.compareTo(cur.key);
            if (cmp == 0) {
                return true;
            }
            cur = cmp < 0 ? cur.left : cur.right;
        }
        return false;
    }

    public boolean remove(T key) {
        if (key == null || root == null) {
            return false;
        }
        int before = count;
        root = deleteRecursive(root, key);
        return count < before;
    }

    private TreeNode<T> deleteRecursive(TreeNode<T> node, T key) {
        if (node == null) {
            return null;
        }
        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.left = deleteRecursive(node.left, key);
        } else if (cmp > 0) {
            node.right = deleteRecursive(node.right, key);
        } else {
            count--;
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            TreeNode<T> successor = findMinNode(node.right);
            node.key = successor.key;
            count++;
            node.right = deleteRecursive(node.right, successor.key);
        }
        return node;
    }

    public T min() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }
        return findMinNode(root).key;
    }

    public T max() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }
        TreeNode<T> cur = root;
        while (cur.right != null) {
            cur = cur.right;
        }
        return cur.key;
    }

    public String preorder() {
        StringBuilder sb = new StringBuilder("[");
        walkPreorder(root, sb);
        return sb.append("]").toString();
    }

    public String inorder() {
        StringBuilder sb = new StringBuilder("[");
        walkInorder(root, sb);
        return sb.append("]").toString();
    }

    public String postorder() {
        StringBuilder sb = new StringBuilder("[");
        walkPostorder(root, sb);
        return sb.append("]").toString();
    }

    public String levelOrder() {
        StringBuilder sb = new StringBuilder("[");
        if (root != null) {
            AnasQueue<TreeNode<T>> queue = new AnasQueue<>();
            queue.enqueue(root);
            while (!queue.isEmpty()) {
                TreeNode<T> cur = queue.dequeue();
                appendItem(sb, cur.key);
                if (cur.left != null) {
                    queue.enqueue(cur.left);
                }
                if (cur.right != null) {
                    queue.enqueue(cur.right);
                }
            }
        }
        return sb.append("]").toString();
    }

    public int height() {
        return computeHeight(root);
    }

    public int leafCount() {
        return computeLeaves(root);
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void clear() {
        root = null;
        count = 0;
    }

    @Override
    public String toString() {
        return inorder();
    }

    private TreeNode<T> findMinNode(TreeNode<T> node) {
        TreeNode<T> cur = node;
        while (cur.left != null) {
            cur = cur.left;
        }
        return cur;
    }

    private void walkPreorder(TreeNode<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        appendItem(sb, node.key);
        walkPreorder(node.left, sb);
        walkPreorder(node.right, sb);
    }

    private void walkInorder(TreeNode<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        walkInorder(node.left, sb);
        appendItem(sb, node.key);
        walkInorder(node.right, sb);
    }

    private void walkPostorder(TreeNode<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        walkPostorder(node.left, sb);
        walkPostorder(node.right, sb);
        appendItem(sb, node.key);
    }

    private int computeHeight(TreeNode<T> node) {
        if (node == null) {
            return 0;
        }
        int lh = computeHeight(node.left);
        int rh = computeHeight(node.right);
        return 1 + (lh > rh ? lh : rh);
    }

    private int computeLeaves(TreeNode<T> node) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return 1;
        }
        return computeLeaves(node.left) + computeLeaves(node.right);
    }

    private void appendItem(StringBuilder sb, T value) {
        if (sb.length() > 1) {
            sb.append(", ");
        }
        sb.append(value);
    }
}
