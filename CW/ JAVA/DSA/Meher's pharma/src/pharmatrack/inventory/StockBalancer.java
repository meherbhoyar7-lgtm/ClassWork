package pharmatrack.inventory;

import pharmatrack.models.Medicine;

public class StockBalancer {
    private class Node {
        Medicine medicine;
        int height;
        Node left, right;

        Node(Medicine medicine) {
            this.medicine = medicine;
            this.height = 1;
        }
    }

    private Node root;

    private int height(Node N) {
        if (N == null) return 0;
        return N.height;
    }

    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;
        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;
        return y;
    }

    private int getBalance(Node N) {
        if (N == null) return 0;
        return height(N.left) - height(N.right);
    }

    public void insertStock(Medicine medicine) {
        root = insertRec(root, medicine);
    }

    private Node insertRec(Node node, Medicine medicine) {
        if (node == null) return (new Node(medicine));

        if (medicine.getMedicineId().compareTo(node.medicine.getMedicineId()) < 0)
            node.left = insertRec(node.left, medicine);
        else if (medicine.getMedicineId().compareTo(node.medicine.getMedicineId()) > 0)
            node.right = insertRec(node.right, medicine);
        else {
            // Update stock if already exists
            node.medicine.setStockLevel(node.medicine.getStockLevel() + medicine.getStockLevel());
            return node;
        }

        node.height = 1 + max(height(node.left), height(node.right));
        int balance = getBalance(node);

        if (balance > 1 && medicine.getMedicineId().compareTo(node.left.medicine.getMedicineId()) < 0)
            return rightRotate(node);

        if (balance < -1 && medicine.getMedicineId().compareTo(node.right.medicine.getMedicineId()) > 0)
            return leftRotate(node);

        if (balance > 1 && medicine.getMedicineId().compareTo(node.left.medicine.getMedicineId()) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && medicine.getMedicineId().compareTo(node.right.medicine.getMedicineId()) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public void displayBalancedInventory() {
        System.out.println("Balanced Stock Inventory (Pre-order traversal):");
        preOrder(root);
    }

    private void preOrder(Node node) {
        if (node != null) {
            System.out.println(node.medicine.getMedicineId() + " (Stock: " + node.medicine.getStockLevel() + ")");
            preOrder(node.left);
            preOrder(node.right);
        }
    }
}
