package NonLinear_DS;

import java.util.Scanner;

/*class Node
{
    int data;
    Node left, right;
    Node(int data)
    {
        this.data = data;
        this.left = this.right = null;
    }
}

class BstOperations
{
    Node root;

    Node insert(Node root, int data)
    {
        if (root == null)
        {
            return new Node(data);
        }

        if (data < root.data)
        {
            root.left = insert(root.left, data);
        } else if (data > root.data)
        {
            root.right = insert(root.right, data);
        }

        return root;
    }

    boolean search(Node root, int key)
    {
        if (root == null)
        {
            return false;
        }

        if (root.data == key)
        {
            return true;
        }
        else if (key < root.data)
        {
            return search(root.left, key);
        }
        else
        {
            return search(root.right, key);
        }
    }

    Node delete(Node root, int key)
    {
        if (root == null)
        {
            return null;
        }

        if (key < root.data)
        {
            root.left = delete(root.left, key);
        }
        else if (key > root.data)
        {
            root.right = delete(root.right, key);
        }
        else
        {
            if (root.left == null && root.right == null)
            {
                return null;
            }
            else if (root.left == null)
            {
                return root.right;
            }
            else if (root.right == null)
            {
                return root.left;
            } else
            {
                int min = findmin(root.right);
                root.data = min;
                root.right = delete(root.right, min);
            }
        }

        return root;
    }

    int findmin(Node node)
    {
        while (node.left != null)
        {
            node = node.left;
        }
        return node.data;
    }

    void inorder(Node root)
    {
        if (root != null)
        {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    void preorder(Node root)
    {
        if (root != null)
        {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    void postorder(Node root)
    {
        if (root != null)
        {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    void Search()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Current tree inorder: ");
        inorder(root);
        System.out.println("\n");

        while (true) {
            System.out.print("Enter number to search (or -1 to exit): ");
            int key = scanner.nextInt();

            if (key == -1) {
                System.out.println("Exiting search mode.");
                break;
            }

            boolean found = search(root, key);
            if (found) {
                System.out.println("✅ Found " + key + " in the tree!");
            } else {
                System.out.println("❌ " + key + " not found in the tree.");
            }
            System.out.println();
        }
        scanner.close();
    }

    public static void main(String[] args)
    {
        BstOperations tree = new BstOperations();
        Scanner scanner = new Scanner(System.in);

        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            tree.root = tree.insert(tree.root, v);
        }

        System.out.println("Inorder Traversal:");
        tree.inorder(tree.root);
        System.out.println("\n");

        tree.Search();

        System.out.println("Deleting leaf node (20):");
        tree.root = tree.delete(tree.root, 20);
        tree.inorder(tree.root);
        System.out.println();

        System.out.println("Deleting node with one child (30):");
        tree.root = tree.delete(tree.root, 30);
        tree.inorder(tree.root);
        System.out.println();

        System.out.println("Deleting node with two children (50):");
        tree.root = tree.delete(tree.root, 50);
        tree.inorder(tree.root);
        System.out.println();

        scanner.close();
    }
}
*/