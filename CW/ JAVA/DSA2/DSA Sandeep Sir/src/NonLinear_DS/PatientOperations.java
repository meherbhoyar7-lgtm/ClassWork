package NonLinear_DS;

class Patient {
    int patientId;
    String name;
    int age;
    String disease;
    Patient left, right;

    Patient(int pid, String name, int age, String disease) {
        this.patientId = pid;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.left = this.right = null;
    }

    @Override
    public String toString() {
        return "ID: " + patientId + ", Name: " + name + ", Age: " + age + ", Disease: " + disease;
    }
}

public class PatientOperations
{
    Patient root;

    // Fixed: Proper recursive insert
    Patient insert(Patient node, int pid, String name, int age, String disease) {
        if (node == null) {
            return new Patient(pid, name, age, disease);
        }
        if (pid < node.patientId) {
            node.left = insert(node.left, pid, name, age, disease);
        } else if (pid > node.patientId) {
            node.right = insert(node.right, pid, name, age, disease);
        }
        return node;
    }

    // Fixed: Proper recursive search (returns Patient or null)
    Patient search(Patient node, int pid) {
        if (node == null) {
            return null;
        }
        if (pid == node.patientId) {
            return node;
        } else if (pid < node.patientId) {
            return search(node.left, pid);
        } else {
            return search(node.right, pid);
        }
    }

    // Fixed: Proper recursive delete
    Patient delete(Patient node, int pid) {
        if (node == null) {
            return null;
        }
        if (pid < node.patientId) {
            node.left = delete(node.left, pid);
        } else if (pid > node.patientId) {
            node.right = delete(node.right, pid);
        } else {
            // Node found
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            } else {
                // Two children: replace with inorder successor
                int minVal = findMin(node.right);
                node.patientId = minVal;
                node.right = delete(node.right, minVal);
            }
        }
        return node;
    }

    // Fixed: Helper to find min value in subtree
    private int findMin(Patient node) {
        int min = node.patientId;
        while (node != null && node.left != null) {
            node = node.left;
            min = node.patientId;
        }
        return min;
    }

    // Fixed: Proper inorder traversal
    private void inorder(Patient node) {
        if (node != null) {
            inorder(node.left);
            System.out.println(node);
            inorder(node.right);
        }
    }

    // Public wrappers for clean API
    public void insert(int pid, String name, int age, String disease) {
        root = insert(root, pid, name, age, disease);
    }

    public Patient search(int pid) {
        return search(root, pid);
    }

    public void delete(int pid) {
        root = delete(root, pid);
    }

    public void inorder() {
        inorder(root);
        System.out.println();
    }

    public static void main(String[] args) {
        PatientOperations ops = new PatientOperations();

        // Insert patients (sorted by patientId)
        ops.insert(101, "Alice", 30, "Fever");
        ops.insert(102, "Bob", 45, "Diabetes");
        ops.insert(100, "Charlie", 25, "Cold");
        ops.insert(103, "Diana", 35, "Hypertension");

        System.out.println("Inorder (sorted by ID):");
        ops.inorder();

        // Search
        Patient found = ops.search(102);
        System.out.println("Found: " + found);

        // Delete
        ops.delete(102);
        System.out.println("After deleting 102:");
        ops.inorder();
    }
}
