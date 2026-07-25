package pharmatrack.inventory;

import pharmatrack.models.Medicine;
import java.util.ArrayList;
import java.util.List;

public class MedicineCatalog {
    private class Node {
        Medicine medicine;
        Node left, right;

        Node(Medicine medicine) {
            this.medicine = medicine;
            left = right = null;
        }
    }

    private Node root;

    public MedicineCatalog() {
        root = null;
    }

    public void insert(Medicine medicine) {
        root = insertRec(root, medicine);
    }

    private Node insertRec(Node root, Medicine medicine) {
        if (root == null) {
            root = new Node(medicine);
            return root;
        }
        if (medicine.getMedicineId().compareTo(root.medicine.getMedicineId()) < 0)
            root.left = insertRec(root.left, medicine);
        else if (medicine.getMedicineId().compareTo(root.medicine.getMedicineId()) > 0)
            root.right = insertRec(root.right, medicine);
        return root;
    }

    public Medicine search(String medicineId) {
        Node result = searchRec(root, medicineId);
        return result != null ? result.medicine : null;
    }

    private Node searchRec(Node root, String medicineId) {
        if (root == null || root.medicine.getMedicineId().equals(medicineId))
            return root;
        if (root.medicine.getMedicineId().compareTo(medicineId) > 0)
            return searchRec(root.left, medicineId);
        return searchRec(root.right, medicineId);
    }

    public List<Medicine> getSortedCatalog() {
        List<Medicine> catalog = new ArrayList<>();
        inorderRec(root, catalog);
        return catalog;
    }

    private void inorderRec(Node root, List<Medicine> catalog) {
        if (root != null) {
            inorderRec(root.left, catalog);
            catalog.add(root.medicine);
            inorderRec(root.right, catalog);
        }
    }
    
    public void printCatalog() {
        List<Medicine> meds = getSortedCatalog();
        if (meds.isEmpty()) {
            System.out.println("Catalog is empty.");
        } else {
            for (Medicine m : meds) {
                System.out.println(m);
            }
        }
    }
}
