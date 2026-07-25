package NonLinear_DS;

class Node {
    int data;
    Node left, right;
    int height;

    Node(int d) {
        this.data = d;
        this.left = this.right = null;
        this.height = 1;
    }
}

public class AvlTree {
    Node root;

    int height(Node n) {
        if (n == null) {
            return 0;
        }
        return n.height;
    }

    int getBalance(Node n) {
        if (n == null) return 0;
        return height(n.left) - height(n.right);
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node t1 = x.right;

        x.right = y;
        y.left = t1;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node insert(Node node, int key) {
        // Standard BST insert
        if (node == null) {
            return new Node(key);
        }
        if (key < node.data) {
            node.left = insert(node.left, key);
        } else if (key > node.data) {
            node.right = insert(node.right, key);
        } else {
            return node; // Duplicate keys not allowed
        }

        // Update height
        node.height = Math.max(height(node.left), height(node.right)) + 1;

        int balance = getBalance(node);

        // LL case
        if (balance > 1 && key < node.left.data) {
            return rightRotate(node);
        }
        // RR case
        if (balance < -1 && key > node.right.data) {
            return leftRotate(node);
        }
        // LR case
        if (balance > 1 && key > node.left.data) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        // RL case
        if (balance < -1 && key < node.right.data) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    Node findMinValueNode(Node node) {
        Node current = node;
        while (current != null && current.left != null) {
            current = current.left;
        }
        return current;
    }

    Node delete(Node node, int key) {
        // Standard BST delete
        if (node == null) {
            return node;
        }
        if (key < node.data) {
            node.left = delete(node.left, key);
        } else if (key > node.data) {
            node.right = delete(node.right, key);
        } else {
            // Node to delete found
            if (node.left == null || node.right == null) {
                Node temp = (node.left != null) ? node.left : node.right;
                if (temp == null) {
                    // No children
                    if (node == root) {
                        root = null;
                    }
                    node = null;
                } else {
                    // One child
                    node = temp;
                }
            } else {
                // Two children
                Node temp = findMinValueNode(node.right);
                node.data = temp.data;
                node.right = delete(node.right, temp.data);
            }
        }

        if (node == null) {
            return node;
        }

        // Update height
        node.height = Math.max(height(node.left), height(node.right)) + 1;

        int balance = getBalance(node);

        // LL case
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rightRotate(node);
        }
        // LR case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        // RR case
        if (balance < -1 && getBalance(node.right) <= 0) {
            return leftRotate(node);
        }
        // RL case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    void preorder(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    void postorder(Node node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }

    boolean search(Node node, int key) {
        if (node == null) {
            return false;
        }
        if (key == node.data) {
            return true;
        }
        if (key < node.data) {
            return search(node.left, key);
        }
        return search(node.right, key);
    }

    // Public wrapper methods
    public void insert(int key) {
        root = insert(root, key);
    }

    public void delete(int key) {
        root = delete(root, key);
    }

    public void inorder() {
        inorder(root);
        System.out.println();
    }

    public void preorder() {
        preorder(root);
        System.out.println();
    }

    public void postorder() {
        postorder(root);
        System.out.println();
    }

    public boolean search(int key) {
        return search(root, key);
    }

    public static void main(String[] args) {
        AvlTree tree = new AvlTree();

        // Insert nodes
        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        tree.insert(40);
        tree.insert(50);
        tree.insert(25);

        System.out.println("Preorder: ");
        tree.preorder();
        System.out.println("Inorder: ");
        tree.inorder();

        // Delete 30
        tree.delete(30);
        System.out.println("After deleting 30 - Preorder: ");
        tree.preorder();

        // Search
        System.out.println("Search 25: " + tree.search(25));
        System.out.println("Search 30: " + tree.search(30));
    }
}
